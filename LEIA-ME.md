# Clube do Livro

Projeto Java de console para cadastrar autores, livros, participantes e encontros de leitura.

**Disciplina:** Programação Orientada à Objto 
**Alunos:** Bruno Moraes e Heitor Freixo

## Executar no NetBeans

1. Extraia o ZIP por completo.
2. No NetBeans com suporte a Maven e JDK 17 ou superior, escolha **Arquivo → Abrir Projeto**.
3. Selecione a pasta **ClubeDoLivro**, que contém o arquivo **pom.xml**.
4. Clique com o botão direito no projeto e escolha **Executar**. Use a janela de saída para digitar as opções e confirme com Enter. Na primeira compilação, o Maven pode precisar de internet para obter os plugins.

## Modelo de dados

O diagrama está em **docs/Modelo_ER.pdf**. PK identifica a chave primária e FK identifica uma chave estrangeira. A marcação 0..N indica zero ou vários registros.

| Relação | Regra usada no projeto |
| --- | --- |
| Autor escreve Livro | Um autor pode ter vários livros. Cada livro possui um autor cadastrado. |
| Livro é discutido em Encontro | Um livro pode ser discutido em vários encontros. Cada encontro discute um livro. |
| Participante medeia Encontro | Um participante pode mediar vários encontros. Cada encontro tem um participante mediador. |

## Roteiro para testar

Cadastre um autor, um livro desse autor e um participante. Ao cadastrar o encontro, selecione os IDs do livro e do mediador e informe a data em dia/mês/ano. O console exibe os IDs disponíveis durante o cadastro.

Use **Listar** para ver os registros e **Buscar** para localizar um ID. Em **Alterar**, confira os dados atuais e digite os novos valores. Encerre o programa e execute novamente para conferir o que foi salvo.

Tente excluir o livro usado pelo encontro. O sistema preserva o vínculo. Para remover todos os cadastros desse teste, exclua primeiro o encontro, depois o livro, o autor e o participante.

## Estrutura

- **clube.modelo** contém as entidades e a interface Entidade.
- **clube.dao** declara uma interface DAO para cada entidade e a classe abstrata DaoFactory.
- **clube.texto** implementa os quatro DAOs e a TxtFileDaoFactory. A classe ArquivoTexto concentra as operações comuns de leitura e gravação.
- **clube.Console** obtém os DAOs pela fábrica e apresenta o menu.
- **conf/configuracao.txt** seleciona a fábrica de arquivos de texto pelo código 2.
- **txt_data/** contém um arquivo UTF-8 por entidade. Depois do cabeçalho e da quantidade de registros, os campos ficam em linhas consecutivas. Os relacionamentos são gravados pelos IDs. A aplicação inicia com os quatro cadastros vazios.
