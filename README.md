# MyChat - OpenRouter AI Chat App

A simple, customizable Android chat interface powered by AI models available via OpenRouter.

## Features

- **Secure API Key Storage**: Your OpenRouter API key is stored securely using Android's EncryptedSharedPreferences
- **Model Selection**: Choose from available OpenRouter models with detailed information
- **Chat Interface**: Clean, modern chat UI with message bubbles and auto-scroll
- **Session Management**: Save, view, and delete chat sessions
- **Persistent Storage**: All conversations are stored locally using Room database
- **Real-time Chat**: Continuous conversation with AI models

## Getting Started

1. **Get an OpenRouter API Key**:
   - Visit [OpenRouter](https://openrouter.ai/) and create an account
   - Generate an API key from your dashboard

2. **Setup the App**:
   - Install and open the app
   - Enter your OpenRouter API key when prompted
   - The app will validate your key by fetching available models

3. **Start Chatting**:
   - Tap the "+" button to start a new chat
   - Select an AI model from the available list
   - Start typing your messages!

## Technical Details

- **Platform**: Android (minimum SDK 24+)
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Repository pattern
- **Networking**: Retrofit for OpenRouter API calls
- **Storage**: Room database for local data persistence
- **Security**: EncryptedSharedPreferences for API key storage

## Project Structure

```
app/src/main/java/com/example/mychat/
├── data/
│   ├── dao/                 # Room DAOs
│   ├── database/            # Database setup
│   ├── model/               # Data models
│   ├── repository/          # Repository pattern
│   └── security/            # Secure storage
├── network/                 # API service and networking
├── navigation/              # Navigation setup
├── ui/
│   ├── screen/              # UI screens
│   ├── viewmodel/           # ViewModels
│   └── theme/               # App theming
└── MainActivity.kt          # Main activity
```

## Dependencies

- **Jetpack Compose**: Modern UI toolkit
- **Room**: Local database
- **Retrofit**: HTTP client for API calls
- **Navigation Compose**: Navigation between screens
- **ViewModel**: UI state management
- **Security Crypto**: Encrypted storage for API keys

## Usage

1. **First Time Setup**: Enter your OpenRouter API key
2. **Model Selection**: Choose from free and paid models
3. **Chat**: Send messages and receive AI responses
4. **Session Management**: View, continue, or delete chat sessions

## Security

- API keys are encrypted and stored securely on device
- No data is sent to external servers except OpenRouter API
- All conversations are stored locally on your device

## Future Enhancements

- Support for paid models with usage tracking
- Conversation export/share functionality
- Dark/light theme switching
- Voice input support
- Offline mode with local AI models

## License

This project is for educational and personal use. Please respect OpenRouter's terms of service when using their API.
