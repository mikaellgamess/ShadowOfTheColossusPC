# Perfil Android para Galaxy A06 4G

Esta branch prepara um perfil inicial conservador para aparelhos Android com
até 4 GiB de RAM física, incluindo o Galaxy A06 4G de 4 GB.

## O que muda

- Na primeira execução sem opções gráficas salvas, o launcher seleciona o
  preset nativo **Baixo**.
- O preset usa escala interna de 0,5× (256 × 224 a partir da referência
  512 × 448), filtragem bilinear e FXAA desligado.
- O ajuste é aplicado uma única vez. Preferências visuais e de apresentação
  já existentes são respeitadas; salvar apenas volume ou o contador de FPS não
  impede a aplicação do perfil inicial.
- Depois da inicialização, o usuário pode trocar o preset normalmente.
- O orçamento do cache também considera uploads ainda em preparação (gravação,
  fila lateral e lote em processamento), para não subestimar o pico transitório
  de memória durante a troca de áreas. A soma usa saturação contra overflow.
- Não forçamos limite de 30 FPS nem desligamos sombras, reflexos ou partículas:
  isso precisa ser medido no aparelho, e o limitador de 30 FPS também pode
  alongar telas de carregamento.

## Validação pendente no aparelho

O CI testa a classificação de memória e compila o código Android. Isso não
substitui a medição no Galaxy A06. A validação no A06 deve registrar:

1. FPS médio e 1% low no santuário, mundo aberto e encontro com colosso.
2. Stutter ao entrar em áreas novas e durante a primeira luta.
3. Memória livre, encerramentos por pressão de memória e estabilidade por
   pelo menos 20 minutos.
4. Temperatura e queda de desempenho após aquecimento.
5. Comparação do preset Baixo com Original, mantendo a mesma cena e condições.

Meta de desenvolvimento: buscar 30 FPS consistentes, sem declarar esse resultado
antes dos testes no aparelho. Nenhuma ISO, BIOS, textura ou outro dado protegido
do jogo é incluído no repositório ou no APK.
