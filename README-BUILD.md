# Classic-Boy - build no GitHub Actions

Estrutura adicionada sobre o codigo descompilado (sources/ + resources/):
- .github/workflows/build.yml - workflow "Build Classic-Boy"
- settings.gradle, build.gradle, gradle.properties
- app/build.gradle - modulo Android apontando para ../sources e ../resources

Pacote: com.portableandroid.classicboy, versao 5.0.5 (56), minSdk 16, targetSdk 29.
Sem dependencias externas: as bibliotecas ja estao descompiladas em sources/.

Primeiro build provavelmente vai falhar com erros de compilacao do codigo
descompilado. Baixe o artefato build-log na aba Actions e corrija a partir
dos primeiros erros, um por vez.
