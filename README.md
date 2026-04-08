# ZoushokiAPI

API REST de cadastro de quadrinhos (mangás e HQs) feita com Javalin para o Assessment da disciplina de Fundamentos de Desenvolvimento Java.

### Endpoints básicos

- `GET /hello` - Retorna "Hello, Javalin!" pra você saber que tá vivo
- `GET /status` - Mostra se está online e a hora atual
- `POST /echo` - Manda um JSON, recebe o mesmo JSON de volta
- `GET /saudacao/{nome}` - Troca o nome por uma saudação personalizada

### Endpoints de quadrinhos

- `POST /quadrinhos` - Cria um novo quadrinho (retorna 201)
- `GET /quadrinhos` - Lista todos os quadrinhos cadastrados
- `GET /quadrinhos/{id}` - Busca um quadrinho específico pelo ID (retorna 404 se não achar)

Cada quadrinho tem: título, autor, gênero, tipo, ano de publicação e quantidade de volumes. Os dados ficam guardados em memória enquanto o servidor está rodando.