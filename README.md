![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&labelColor=ED8B00&color=808080&logo=OpenJDK&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.2-ED8B00?style=for-the-badge&labelColor=6db33f&color=808080&logo=Spring%20Boot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6.4-6DB33F?style=for-the-badge&labelColor=6DB33F&color=808080&logo=Spring%20Security&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.0-85EA2D?style=for-the-badge&labelColor=85EA2D&color=808080&logo=Swagger&logoColor=black)
![Kubernets](https://img.shields.io/badge/Kubernetes-326CE5?style=for-the-badge&labelColor=326CE5&color=808080&logo=Kubernetes&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&labelColor=2496ED&color=808080&logo=Docker&logoColor=white)
![Git](https://img.shields.io/badge/GitHub-Repo-007EC6?style=for-the-badge&labelColor=181717&color=007EC6&logo=github&logoColor=white)

## 📝 Description
### Marketplace App
Gestão de ingressos com alocação de lugar

## 💡 **Observação:**
#### 1) A aplicação pode ser testata usando o Hal Explorer

##  🔗 Useful links
| Descrição        | URL                                                          |
| :--------------- | :----------------------------------------------------------- |
| Repositorio      | [GitHub](https://github.com/CarlosEduardoFaria/marketplace)  |
| Documentação     | [Swagger](http://localhost:8080/swagger-ui/index.html)       |
| Testes           | [Hal Explorer](http://localhost:8080/)                       |

## 🧪 Testes com Postman (Geração de Dados Dinâmicos)

Para facilitar a criação de registros de clientes (`Customer`) com endereços (`Address`) sem conflitos de e-mail duplicado, utilize a configuração abaixo na sua requisição `POST` no Postman.

### 1. Pre-request Script
Adicione o script abaixo na aba **Scripts > Pre-request** da requisição para gerar dados aleatórios antes de cada envio:

```javascript
// Dados do usuário
const firstName = pm.variables.replaceIn('{{\$randomFirstName}}');
const lastName = pm.variables.replaceIn('{{\$randomLastName}}');
const email = `${firstName.toLowerCase()}.${lastName.toLowerCase()}.${Date.now()}@exemplo.com`;

// Dados do endereço
const street = pm.variables.replaceIn('{{\$randomStreetAddress}}');
const city = pm.variables.replaceIn('{{\$randomCity}}');

// Gerando Estado (UF) e CEP válidos no padrão brasileiro
const estados = ["SP", "RJ", "MG", "RS", "PR", "SC", "BA", "PE", "CE", "DF"];
const state = estados[Math.floor(Math.random() * estados.length)];

const cepParte1 = Math.floor(10000 + Math.random() * 90000);
const cepParte2 = Math.floor(100 + Math.random() * 900);
const postalCode = `${cepParte1}-${cepParte2}`;

// Salvando as variáveis para uso no Body
pm.variables.set("firstName", firstName);
pm.variables.set("lastName", lastName);
pm.variables.set("email", email);
pm.variables.set("street", street);
pm.variables.set("city", city);
pm.variables.set("state", state);
pm.variables.set("postalCode", postalCode);
```

### 2. Request Body (JSON)
Na aba **Body**, selecione **raw** e o formato **JSON**, utilizando as variáveis geradas:

```json
{
  "firstName": "{{firstName}}",
  "lastName": "{{lastName}}",
  "email": "{{email}}",
  "address": {
    "street": "{{street}}",
    "postalCode": "{{postalCode}}",
    "city": "{{city}}",
    "state": "{{state}}"
  }
}
```

## 🚀 Endpoints da API (HAL Explorer)

A raiz da API (`http://localhost:8080/`) expõe os recursos `customers` e `profile`.

---

### 1. Recurso: `customers`
Base URL: `http://localhost:8080/customers`

#### 🔹 Listar clientes (com paginação, ordenação e projeção)
* **Path:** `GET http://localhost:8080/customers?page=0&size=10&sort=firstName,asc`
* **Path com Projection:** `GET http://localhost:8080/customers?projection=except`
* **JSON (Body):** *Não utiliza.*

#### 🔹 Buscar cliente por ID
* **Path:** `GET http://localhost:8080/customers/1`
* **Path com Projection:** `GET http://localhost:8080/customers/1?projection=except`
* **JSON (Body):** *Não utiliza.*

#### 🔹 Criar um novo cliente (`POST`)
*Dispara o evento `@HandleAfterCreate`.*
* **Path:** `POST http://localhost:8080/customers`
* **JSON (Body):**
```json
{
  "firstName": "João",
  "lastName": "Silva",
  "email": "joao.silva@exemplo.com",
  "address": {
    "street": "Rua das Flores, 123",
    "postalCode": "20000-000",
    "city": "Rio de Janeiro",
    "state": "RJ"
  }
}
```

#### 🔹 Atualização completa do cliente (`PUT`)
*Dispara o evento `@HandleAfterSave`.*
* **Path:** `PUT http://localhost:8080/customers/1`
* **JSON (Body):**
```json
{
  "firstName": "João",
  "lastName": "Santos Silva",
  "email": "joao.santos@exemplo.com",
  "address": {
    "street": "Avenida Brasil, 500",
    "postalCode": "21000-000",
    "city": "Rio de Janeiro",
    "state": "RJ"
  }
}
```

#### 🔹 Atualização parcial do cliente (`PATCH`)
*Dispara o evento `@HandleAfterSave`.*
* **Path:** `PATCH http://localhost:8080/customers/1`
* **JSON (Body):**
```json
{
  "email": "joao.novo@exemplo.com"
}
```

#### 🔹 Excluir um cliente (`DELETE`)
*Dispara o evento `@HandleAfterDelete`.*
* **Path:** `DELETE http://localhost:8080/customers/1`
* **JSON (Body):** *Não utiliza.*

---

### 2. Recurso: `profile` (Metadados e Esquemas)
Base URL: `http://localhost:8080/profile`

#### 🔹 Listar perfis disponíveis
* **Path:** `GET http://localhost:8080/profile`
* **JSON (Body):** *Não utiliza.*

#### 🔹 Consultar metadados ALPS de `customers`
* **Path:** `GET http://localhost:8080/profile/customers`
* **JSON (Body):** *Não utiliza.*

#### 🔹 Consultar JSON Schema de `customers`
*(Adicione o Header `Accept: application/schema+json` na requisição)*
* **Path:** `GET http://localhost:8080/profile/customers`
* **JSON (Body):** *Não utiliza.*



## 💡 Dica sobre o HAL Explorer

Ao acessar http://localhost:8080/ no navegador, o HAL Explorer mostrará o link customers na seção Links. 
1) Clicando no ícone de seta verde (GET) ao lado dele, você navega pelos registros; 
2) clicando no ícone de sinal de mais (POST), o próprio HAL Explorer abre um formulário dinâmico baseado no esquema da sua entidade.
