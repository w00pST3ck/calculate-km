# calculate-km

**calculate-km** é um app Android simples que mostra uma janela flutuante por cima do app de entregador do iFood com os números que importam em cada oferta: ganho por quilômetro, ganho por hora, tempo estimado até o destino e um veredito geral dizendo se a corrida vale a pena.

> 🇺🇸 [Read in English](README.md)

## Por quê

As ofertas de entrega ficam só alguns segundos na tela. Não dá tempo de calcular se a oferta paga bem depois de descontar o combustível. O calculate-km faz a conta por você, para você decidir rápido.

O app **só mostra informações**. Ele nunca aceita nem recusa ofertas por você: a decisão é sempre sua.

## Funcionalidades (planejadas)
Veja o [roadmap completo](ROADMAP.md)

- [ ] **Cálculos principais:** ganho por km, ganho por hora e lucro líquido depois do combustível
- [ ] **Calculadora manual:** digite o valor, a distância e o tempo da oferta para receber um veredito
- [ ] **Configurações:** consumo do veículo, preço do combustível e suas metas mínimas (por km e por hora)
- [ ] **Botão flutuante:** abra a calculadora por cima do app do iFood sem trocar de app
- [ ] **Leitura automática:** lê a oferta na tela e mostra na hora um veredito verde ou vermelho
- [ ] **Histórico:** salve suas corridas e veja resumos do dia e da semana

O suporte a outras plataformas pode vir no futuro.

## Status

🚧 Desenvolvimento inicial: a configuração do projeto está pronta e o próximo passo são os cálculos principais.

## Tecnologias

- Kotlin
- Android SDK com Views (sem Jetpack Compose)
- Versão mínima do Android: 8.0 (API 26)

## Como compilar

1. Clone o repositório
2. Abra no Android Studio
3. Rode a configuração `app` em um celular ou emulador

## Licença

Este projeto está sob a [GNU General Public License v3.0](LICENSE).

## Aviso

O calculate-km é um projeto independente e não tem ligação, aprovação ou patrocínio do iFood.