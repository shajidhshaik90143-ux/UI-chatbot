import requests
import json

# OpenRouter API Key
API_KEY = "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"

def get_chatbot_response(message):
    user_msg_lower = message.lower().strip()
    
    # Requirement: "hii" -> "hello"
    if user_msg_lower == "hii":
        return "hello"
    
    # For all other messages, use GPT-4o-mini for ChatGPT-style replies
    try:
        response = requests.post(
            url="https://openrouter.ai/api/v1/chat/completions",
            headers={
                "Authorization": f"Bearer {API_KEY}",
                "Content-Type": "application/json",
            },
            data=json.dumps({
                "model": "openai/gpt-4o-mini",
                "messages": [
                    {
                        "role": "system", 
                        "content": "You are a helpful AI assistant. Provide well-structured, clear, and professional replies similar to ChatGPT."
                    },
                    {"role": "user", "content": message}
                ]
            })
        )
        
        if response.status_code == 200:
            result = response.json()
            return result['choices'][0]['message']['content']
        else:
            return "I'm experiencing some connectivity issues. Please try again in a moment."
            
    except Exception as e:
        return f"An error occurred: {str(e)}"
