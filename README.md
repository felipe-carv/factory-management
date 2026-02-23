🏭 Factory Management System
Desafio técnico para a Projedata. Este sistema gerencia a produção de uma fábrica, otimizando a fabricação de produtos com base no maior valor de venda para maximizar o lucro.

🚀 Tecnologias Utilizadas
Back-end: Java 21, Spring Boot 3, Spring Data JPA, H2 Database (Banco em memória).

Front-end: Vue.js 3 (Vite), Vue Router, Axios.

Testes: JUnit 5 e Mockito para garantir a lógica de produção.

🛠️ Como Executar
1. Back-end
Bash
cd factory-backend
./mvnw spring-boot:run
A API estará disponível em: http://localhost:8080.

Para rodar os testes unitários: ./mvnw test.

2. Front-end
Bash
cd factory-frontend
npm install
npm run dev
Acesse: http://localhost:5173.

💡 Funcionalidades
CRUD de Insumos: Cadastro, edição e exclusão de matérias-primas.

CRUD de Produtos: Gerenciamento de produtos e sua composição.

Algoritmo de Otimização: Sugere a produção ideal baseada no estoque disponível e priorizando itens de maior valor unitário.