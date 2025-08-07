# SPARK Jarvis - Android App 📱

**Just A Rather Very Intelligent System - Mobile Edition**

A sophisticated AI assistant app for Android devices, inspired by Jarvis from Iron Man. Features voice interaction, multilingual support (English & Telugu), and ChatGPT-like intelligence.

![Android](https://img.shields.io/badge/Android-21%2B-green.svg)
![APK](https://img.shields.io/badge/APK-Ready-blue.svg)
![Tested](https://img.shields.io/badge/Tested-Vivo%20Y51A-orange.svg)

## ✨ Features

### 🤖 AI Capabilities
- **ChatGPT-like responses** with Jarvis personality
- **Offline mode** with intelligent fallback responses
- **Multilingual support** (English & Telugu)
- **Context-aware conversations**

### 🎤 Voice Features
- **Speech-to-text** using Android's built-in recognition
- **Text-to-speech** with male/female voice options
- **Real-time voice interaction**
- **Microphone permission handling**

### 📱 Mobile-Optimized UI
- **Dark theme** inspired by Iron Man's interface
- **Material Design 3** components
- **Responsive chat interface**
- **Touch-friendly controls**

### 🔐 Security
- **Passkey authentication** (SPARK@02)
- **Secure splash screen**
- **Permission management**

## 📲 Installation

### For Vivo Y51A (Direct Installation)

1. **Download the APK** from the build output:
   - Location: `app/build/outputs/apk/debug/app-debug.apk`

2. **Enable Unknown Sources**:
   - Go to Settings → Security → Unknown Sources
   - Enable "Install from Unknown Sources"

3. **Install the APK**:
   - Copy the APK file to your phone
   - Tap on the APK file to install
   - Grant necessary permissions

4. **Launch the app**:
   - Find "SPARK Jarvis" in your app drawer
   - Enter passkey: `SPARK@02`
   - Start chatting with Jarvis!

### System Requirements

- **Android Version**: 5.0 (API 21) or higher
- **RAM**: 2GB minimum, 4GB recommended
- **Storage**: 50MB free space
- **Microphone**: Required for voice features
- **Internet**: Optional (for full AI features)

## 🛠️ Building from Source

### Prerequisites

- **Android Studio** 4.0 or higher
- **Java 8** or higher
- **Android SDK** with API 21+
- **Gradle** (included with Android Studio)

### Build Steps

1. **Open in Android Studio**:
   ```bash
   # Open the android-app folder in Android Studio
   ```

2. **Sync Gradle**:
   - Android Studio will automatically sync dependencies

3. **Build APK**:
   ```bash
   # Using Gradle command line
   ./gradlew assembleDebug
   
   # Or use the batch file
   ./build-apk.bat
   ```

4. **Install on Device**:
   ```bash
   # Via ADB
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## 🎯 Usage Guide

### First Launch

1. **Splash Screen**: Shows SPARK Jarvis branding
2. **Authentication**: Enter passkey `SPARK@02`
3. **Main Interface**: Chat and voice controls

### Text Chat

- Type your message in the input field
- Tap **Send** or press Enter
- Jarvis responds in both text and voice

### Voice Commands

- Tap the **🎤 Voice** button
- Speak your command clearly
- Jarvis processes and responds

### Voice Settings

- Use the dropdown to select **Male** or **Female** voice
- Voice changes apply immediately

### Examples

**English Commands:**
- "Hello Jarvis, how are you?"
- "What time is it?"
- "Tell me about AI"

**Telugu Commands:**
- "హలో జార్విస్, మీరు ఎలా ఉన్నారు?"
- "ఇప్పుడు ఎంత సమయం?"

## ⚙️ Configuration

### OpenAI API Setup (Optional)

For full AI capabilities:

1. **Get an API key** from [OpenAI](https://platform.openai.com/api-keys)
2. **Update AIService.java**:
   ```java
   // In AIService.java, replace the API key check
   // Or add settings screen functionality
   ```

### Offline Mode

The app works without internet connection:
- Basic conversation responses
- Time and date queries
- Simple commands
- Telugu language support

## 📂 Project Structure

```
android-app/
├── app/
│   ├── src/main/
│   │   ├── java/com/spark/jarvis/
│   │   │   ├── MainActivity.java          # Main activity
│   │   │   ├── SplashActivity.java        # Splash screen
│   │   │   ├── AuthActivity.java          # Authentication
│   │   │   ├── adapter/
│   │   │   │   └── ChatAdapter.java       # Chat messages
│   │   │   ├── model/
│   │   │   │   ├── ChatMessage.java       # Message model
│   │   │   │   └── VoiceType.java         # Voice types
│   │   │   └── service/
│   │   │       ├── AIService.java         # AI processing
│   │   │       └── VoiceService.java      # Voice handling
│   │   ├── res/
│   │   │   ├── layout/                    # UI layouts
│   │   │   ├── values/                    # Colors, strings, themes
│   │   │   ├── drawable/                  # Icons and backgrounds
│   │   │   └── mipmap-*/                  # App icons
│   │   └── AndroidManifest.xml            # App configuration
│   └── build.gradle                       # App dependencies
├── build.gradle                           # Project configuration
├── settings.gradle                        # Project settings
├── build-apk.bat                         # Build script
└── README.md                             # This file
```

## 🔧 Customization

### Adding New Languages

1. **Update strings.xml** with new language resources
2. **Modify AIService.java** language detection
3. **Add TTS language support**

### Changing Themes

1. **Edit colors.xml** for new color scheme
2. **Update themes.xml** for styling
3. **Modify drawable resources**

### Adding Features

1. **Create new activities/fragments**
2. **Update AndroidManifest.xml**
3. **Add necessary permissions**

## 🐛 Troubleshooting

### Common Issues

**App won't install:**
- Enable "Unknown Sources" in Security settings
- Check if APK is corrupted during transfer
- Ensure sufficient storage space

**Voice not working:**
- Grant microphone permission
- Check device audio settings
- Restart the app

**AI not responding:**
- Check internet connection (for online mode)
- Verify OpenAI API key (if configured)
- Try offline mode commands

**Authentication fails:**
- Ensure passkey is exactly: `SPARK@02`
- Check for extra spaces or characters
- Restart app if needed

### Performance Tips

- **Clear chat history** periodically
- **Close other apps** for better performance
- **Update Android OS** for latest features
- **Free up storage** space

## 📱 Device Compatibility

### Tested Devices

- ✅ **Vivo Y51A** - Fully compatible
- ✅ **Android 5.0+** - General compatibility
- ✅ **Most Android phones** - Should work

### Known Limitations

- **Android 4.4 and below** - Not supported
- **Very old devices** - May be slow
- **No Google Play Services** - Limited features

## 🚀 Future Enhancements

### Planned Features

- **Settings screen** for API key configuration
- **Chat history** persistence
- **Voice training** for better recognition
- **Plugin system** for extensions
- **Cloud sync** for conversations

### Contributing

Feel free to contribute:
1. Fork the repository
2. Create feature branch
3. Make changes
4. Test on devices
5. Submit pull request

## 📄 License

This project is for educational and personal use. Please ensure compliance with:
- OpenAI's terms of service (if using API)
- Android development guidelines
- Third-party library licenses

## 📞 Support

For issues or questions:

1. **Check troubleshooting** section above
2. **Review device compatibility**
3. **Test on different devices**
4. **Check Android version** requirements

---

**SPARK Jarvis Android**: *Your AI assistant, now in your pocket* 📱🤖

Made with ❤️ for Android users and Iron Man fans! 