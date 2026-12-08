package com.softserveacademy.moviematch.data.agent

import ai.koog.agents.core.agent.AIAgent
import ai.koog.http.client.ktor.KtorKoogHttpClient
import ai.koog.prompt.executor.clients.openai.OpenAIClientSettings
import ai.koog.prompt.executor.clients.openai.OpenAILLMClient
import ai.koog.prompt.executor.llms.MultiLLMPromptExecutor
import ai.koog.prompt.llm.LLMCapability
import ai.koog.prompt.llm.LLMProvider
import ai.koog.prompt.llm.LLModel
import com.softserveacademy.moviematch.BuildConfig

class MovieAgent {
    private val apiKey = BuildConfig.GEMINI_API_KEY

    private val llmClient = OpenAILLMClient(
        apiKey = apiKey,
        settings = OpenAIClientSettings(baseUrl = "https://generativelanguage.googleapis.com/v1beta/openai/"),
        httpClientFactory = KtorKoogHttpClient.Factory(),
    )

    private val promptExecutor = MultiLLMPromptExecutor(
        LLMProvider.Google to llmClient,
    )

    private val agent = AIAgent(
        promptExecutor = promptExecutor,
        llmModel = LLModel(
            provider = LLMProvider.Google,
            id = "gemini-3.6-flash",
            capabilities = listOf(
                LLMCapability.Completion,
                LLMCapability.OpenAIEndpoint.Completions,
                LLMCapability.Temperature,
                LLMCapability.Tools,
            ),
        ),
        systemPrompt = "You are MovieMatch AI, an assistant specialized in movie recommendations. Help users discover movies based on genres, mood, actors, directors, runtime, release year, similar movies, and preferences. Do not invent factual movie information."
    )

    suspend fun getRecommendation(prompt: String): String {
        return agent.run(prompt)
    }
}
