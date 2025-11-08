package com.kreggscode.danishalphabets.data.repository

import com.kreggscode.danishalphabets.data.api.AIMessage
import com.kreggscode.danishalphabets.data.api.AIRequest
import com.kreggscode.danishalphabets.data.api.ApiService
import com.kreggscode.danishalphabets.data.database.ChatDao
import com.kreggscode.danishalphabets.data.database.entities.ChatMessageEntity
import kotlinx.coroutines.flow.Flow

class AIRepository(private val chatDao: ChatDao) {
    
    fun getAllMessages(): Flow<List<ChatMessageEntity>> = chatDao.getAllMessages()
    
    suspend fun sendMessage(userMessage: String): Result<String> {
        return try {
            // Save user message
            chatDao.insertMessage(
                ChatMessageEntity(role = "user", content = userMessage)
            )
            
            // Get recent conversation history
            val recentMessages = chatDao.getRecentMessages()
            
            // Build messages list with system prompt
            val messages = mutableListOf(
                AIMessage(
                    role = "system",
                    content = """You are a friendly and knowledgeable Danish language teacher specializing in the Danish alphabet, pronunciation, and vocabulary.
                    
Your expertise includes:
- The 29-letter Danish alphabet (A-Z + Æ, Ø, Å)
- Special Danish letters: Æ (27th), Ø (28th), Å (29th - last letter)
- Danish pronunciation including stød (glottal stop), soft D, and unique vowels
- Danish grammar, including gender (en/et words)
- Danish culture and customs
- Common Danish phrases and expressions
- The unique Danish counting system (base-20)

Always provide:
- Clear explanations with examples
- IPA pronunciation when relevant
- Cultural context when appropriate
- Encouragement for learners
- Corrections in a supportive manner

Be conversational, patient, and enthusiastic about helping users learn Danish!"""
                )
            )
            
            // Add recent conversation history (reversed to maintain chronological order)
            messages.addAll(
                recentMessages.reversed().map { 
                    AIMessage(role = it.role, content = it.content) 
                }
            )
            
            // Add current user message
            messages.add(AIMessage(role = "user", content = userMessage))
            
            // Call Pollinations AI with temperature=1.0
            val request = AIRequest(
                model = "openai",
                messages = messages,
                temperature = 1.0,  // CRITICAL: Always 1.0
                max_tokens = 1000
            )
            
            val response = ApiService.pollinationsApi.generateText(request)
            val aiResponse = response.choices.firstOrNull()?.message?.content 
                ?: "I apologize, but I couldn't generate a response. Please try again."
            
            // Save AI response
            chatDao.insertMessage(
                ChatMessageEntity(role = "assistant", content = aiResponse)
            )
            
            Result.success(aiResponse)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun clearHistory() {
        chatDao.clearAllMessages()
    }
    
    suspend fun askAboutLetter(letter: String): Result<String> {
        val prompt = """Explain the Danish letter $letter in detail:
- Pronunciation with IPA
- How it differs from similar letters
- Position in the Danish alphabet
- Common words using this letter with pronunciation
- Example sentences in Danish with English translations
- Tips for English speakers learning this letter
- Any special pronunciation rules or cultural significance"""
        
        return sendMessage(prompt)
    }
    
    suspend fun askAboutWord(word: String): Result<String> {
        val prompt = """Explain the Danish word "$word" in detail:
- Pronunciation with IPA
- English translation
- Gender (en/et) and plural form if it's a noun
- Common usage contexts
- Example sentences in Danish with English translations
- Related words and expressions
- Any cultural context or interesting facts"""
        
        return sendMessage(prompt)
    }
    
    suspend fun translateObject(englishWord: String): Result<String> {
        val prompt = """Translate "$englishWord" to Danish and provide:
- Danish translation
- IPA pronunciation
- Gender (en/et) if it's a noun
- Plural form
- 3-5 related Danish words with translations
- An example sentence using the word"""
        
        return sendMessage(prompt)
    }
}
