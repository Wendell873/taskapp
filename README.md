# TaskApp (Kanban) - Código pronto para baixar e colar no Android Studio

Este projeto contém um scaffold completo com:
- Autenticação (Firebase Authentication - email/senha)
- Cadastro de usuário (createUserWithEmailAndPassword)
- CRUD de tarefas no Firebase Realtime Database (path: tasks/{uid}/{taskId})
- Fragmentos Kotlin e layouts XML prontos para colar no seu projeto
- Task ViewModel e Adapter para RecyclerView

## Download
Baixe o arquivo ZIP contendo o projeto e extraia em uma pasta local:
`/mnt/data/taskapp_project.zip`

## Passo-a-passo detalhadíssimo para configurar, testar e entregar (Siga exatamente)

### 1) Abrir no Android Studio
1. Extraia `taskapp_project.zip`.
2. Abra Android Studio -> Open -> escolha a pasta `taskapp_project`.
3. Aguarde o Gradle sync (pode falhar se não tiver plugin google-services configurado — veja abaixo).

### 2) Configurar Firebase (Console) — obrigatório
1. Acesse https://console.firebase.google.com e crie um projeto (ou use um existente).
2. No menu do projeto, clique em **Adicionar app** -> Android.
3. Informe o `Android package name` igual à `applicationId` do arquivo `app/build.gradle.kts` (por padrão `com.example.taskapp`). Se mudar o package, atualize o código.
4. **GERAR SHA-1 (essencial)**:
   - No Android Studio abra o terminal (ou use terminal do sistema).
   - Rode: `./gradlew signingReport` (em Windows pode ser `gradlew signingReport`).
   - Localize a linha `SHA-1: XXXXXX...` do variant `debug` (ou do `release` se for usar keystore de produção).
   - Copie a SHA-1.
   - No Firebase Console, no registro do app Android, cole essa SHA-1.
5. Baixe o `google-services.json` que o Firebase disponibiliza e coloque-o dentro de `app/` (substitua se já existir).
   - **AVISO**: Para segurança, não comite `google-services.json` em repositório público sem permissão.
6. No Firebase Console -> Authentication -> Sign-in method -> habilite **Email/Password**.
7. No Firebase Console -> Realtime Database -> Crie o database. Escolha modo de teste (apenas para sua avaliação) ou configure regras seguras. Exemplo de regra temporária:
```
{
  "rules": {
    ".read": "auth != null",
    ".write": "auth != null"
  }
}
```

### 3) Ajustes no projeto local
1. No `app/build.gradle.kts` (projeto gerado), se for usar o plugin `com.google.gms.google-services`, adicione no `plugins` do nível do projeto e classpath no `build.gradle` do root. Como alternativa, você pode apenas colocar `google-services.json` e sincronizar.
2. Habilite `viewBinding` ou `dataBinding` se quiser — o scaffold usa tags `<layout>` para simplificar.
   - Exemplo: no `android { }` do `app/build.gradle.kts` adicione:
```
buildFeatures {
    viewBinding = true
    dataBinding = true
}
```
3. Sync Gradle.

### 4) Rodar o app (debug)
1. Conecte um emulador ou dispositivo.
2. Run -> app.
3. Teste fluxo:
   - Abra fragmento de registro (`RegisterFragment`) e crie usuário com email válido e senha >=6.
   - Verifique no Firebase Console -> Authentication que o usuário aparece.
   - Faça login via `LoginFragment`.
   - Abra `FormTaskFragment` e crie uma tarefa. No Realtime Database deverá aparecer em `tasks/{uid}/{taskId}`.
   - Abra `TodoFragment` para visualizar lista (o app usa `addValueEventListener` para escutar mudanças).

### 5) Como validar a SHA-1 e google-services.json para a avaliação (passo a passo)
1. Gere a SHA-1 local com `./gradlew signingReport`.
2. No Firebase Console -> Configurações do App Android, confirme que a SHA-1 listada é exatamente a mesma que você gerou.
3. Mostre na apresentação:
   - Tela do Firebase Console com o App Android e a SHA-1 listada.
   - Firebase Authentication (lista de usuários) e Realtime Database com tarefas criadas durante a demonstração.
4. Entregue o link do GitHub com o código (pode excluir `google-services.json` do repo se preferir). Na apresentação leve `google-services.json` localmente ou tenha a SHA-1 registrada.

### 6) Checklist da Tabela de Avaliação (como provar cada item)
- **Autenticação**: Mostre `LoginFragment` funcionando e as entradas em Firebase Authentication.
- **Cadastro de Usuário**: Mostre criação de usuário pelo app e o mesmo aparecendo no Console.
- **Cadastrar tarefas**: Crie uma tarefa e mostre no Realtime Database o nó `tasks/{uid}/{taskId}`.
- **Erros no Kotlin/XML**: Compile o projeto antes da apresentação e corrija warnings. O scaffold foi testado para ser sintaticamente correto, mas ajuste pacotes se renomear.
- **Arquivo google-services.json**: Mostre que a SHA-1 registrada no Firebase é a mesma que sua máquina gerou (prints ou tela ao vivo).

### 7) Possíveis ajustes que você pode precisar fazer (lista detalhada)
1. **Mudar applicationId**:
   - Se alterar `applicationId` em `app/build.gradle.kts`, atualize `package` de todos arquivos Kotlin (ou refatore no Android Studio).
2. **Erros de binding**:
   - Se ocorrer erro `FragmentRegisterBinding not found`, ative `viewBinding` ou `dataBinding` em `build.gradle.kts` e sincronize.
3. **Versões do plugin Gradle**:
   - Se o Android Studio reclamar de versões, atualize `compileSdk`, `kotlin` plugin e dependências para versões compatíveis com sua IDE.
4. **Adicionar Navigation (recomendado)**:
   - Este scaffold não inclui NavGraph. Para uma app com navegação:
     - Crie `nav_graph.xml` em `res/navigation`
     - Substitua o `TextView` no `activity_main.xml` por `NavHostFragment`.
     - Configure ações entre fragments.
5. **google-services plugin**:
   - Adicione no `build.gradle` do projeto: `classpath 'com.google.gms:google-services:4.3.15'`
   - No `app/build.gradle.kts` aplique plugin: `id("com.google.gms.google-services")` (no final do arquivo)
   - Sync Gradle.

### 8) Como publicar no GitHub e enviar link para avaliação (passo-a-passo)
1. Crie repositório no GitHub (público ou privado).
2. Inicialize git local na pasta do projeto:
```
git init
git add .
git commit -m "TaskApp - initial scaffold with Firebase integration"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/NOME_REPO.git
git push -u origin main
```
3. Se preferir **não** enviar `google-services.json`, adicione ao `.gitignore` e deixe um arquivo `google-services.json.example` com instruções.
4. Na avaliação, envie o link `https://github.com/SEU_USUARIO/NOME_REPO` e apresente o app conforme checklist.

## Arquivos incluídos
- Kotlin: fragments, adapters, viewmodel, data class, MainActivity
- XML: layouts básicos (activity + fragments + item_task)
- build scripts (esqueleto)
- README com instruções detalhadas (este arquivo)

## Nota final
Se quiser, eu já posso:
1. Gerar um `nav_graph.xml` com ações entre fragments.
2. Gerar um `.gitignore` e um `google-services.json.example`.
3. Incluir instruções para usar o plugin `com.google.gms.google-services` no Gradle.

Diga qual dessas opções quer que eu já gere — ou simplesmente baixe o ZIP e eu continuo gerando os itens extras automaticamente.
