PARASITA — A SEGUNDA CONSCIÊNCIA
Minecraft Java 1.20.1 | Forge 47.2.0 | Java 17

PACOTE CORRIGIDO:
- Corrigidas as três chamadas de partículas: agora usam ServerLevel.sendParticles.
- Mantido o modid parasita e as versões solicitadas.
- Inclui esporo, garra, foco de tentáculos, amuleto do rugido e sussurros noturnos.

ESTE É O CÓDIGO-FONTE, NÃO UM JAR COMPILADO.
Não afirmamos que o build passou: ele precisa ser executado no GitHub Actions.

COMANDOS DE TESTE:
 /give @p parasita:parasite_spore
 /give @p parasita:symbiote_claw
 /give @p parasita:tendril_focus
 /give @p parasita:roar_charm

Para compilar no GitHub, envie o conteúdo desta pasta para o repositório.
O workflow .github/workflows/build.yml deve executar `gradle build --no-daemon`
com Java 17 e Gradle 8.1.1.
