# MEGA BRAIN — Android

Aplicativo Android nativo em Kotlin + Jetpack Compose.

## Recursos

- MEGA BRAIN em modo local de demonstração.
- **A Grande Aventura da Família**, jogo incorporado ao aplicativo.
- O jogo é carregado de `app/src/main/assets` e funciona sem internet.
- Personagens da família com sprites desenhados no próprio jogo: duas meninas, pai e mãe, com as características definidas no projeto.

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
