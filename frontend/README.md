# Frontend Angular - Gestão de Benefícios

Projeto Angular standalone para consumir a API de benefícios.

## Como rodar

```bash
npm install
npm start
```

A aplicação sobe em `http://localhost:4200`.

## Proxy

O projeto já possui `proxy.conf.json` para encaminhar chamadas `/api` para:

- `http://localhost:8081`

Assim, o service usa:

- `/api/v1/beneficios`

## Funcionalidades

- Listagem de benefícios
- Cadastro de benefício
- Edição de benefício
- Exclusão de benefício
- Transferência entre benefícios

## Estrutura

```text
src/app/
├── models/
├── services/
└── pages/beneficios/
```
