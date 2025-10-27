Feature: Desafio QA Automation - Browser Windows

  Como um usuário
  Eu quero testar a funcionalidade de nova janela/aba
  Para garantir que a comunicação e o conteúdo estão corretos

  @UI @BrowserWindows

  Scenario: Validação de Nova Janela (Browser Windows)

    Given que estou na página inicial do DemoQA
    And   eu navego para o sub-menu "Browser Windows"
    When  eu clico no botão "New Window" para abrir uma nova janela
    Then  uma nova janela deve ser aberta e conter a mensagem "This is a sample page"
    And   eu fecho a nova janela e volto para a janela principal