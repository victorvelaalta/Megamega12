# MEGA BRAIN — Android

Aplicativo Android nativo em Kotlin + Jetpack Compose.

## Estado atual
Esta é a primeira base instalável do projeto: interface de chat, seleção de áreas de trabalho e fluxo local de demonstração. **Ainda não é uma IA conectada**. A integração real exige um backend seguro; não coloque chaves de API dentro do APK.

## Gerar APK automaticamente
O GitHub Actions executa o workflow em `.github/workflows/android-apk.yml` a cada push na branch `main`, ou manualmente pela aba **Actions**.

Quando a execução terminar com sucesso:
1. Abra a aba **Actions** do repositório.
2. Selecione **Build Android APK** e a execução mais recente.
3. Na seção **Artifacts**, baixe **MEGA-BRAIN-APK**.
4. Extraia o ZIP e instale `app-debug.apk` no Android. Talvez seja necessário permitir instalação pelo navegador/gerenciador de arquivos.

## Requisitos técnicos
- Android Studio / Android Gradle Plugin 8.7.3
- JDK 17
- Gradle 8.9
- Android SDK 35

O APK debug é destinado a testes. Para distribuição pública, configure assinatura de release e valide o aplicativo em dispositivos reais.
