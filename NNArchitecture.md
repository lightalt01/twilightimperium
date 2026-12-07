### Architecture of the TI4 ai
#### in a markdown so i don't forget

- Doesn't react to everything on every turn, but rather, features a set of controllable weights that can correspond to different in-game behaviors
For example, aggression, research, strategy, and other arbitrary characteristics that make up a competent player with their different decisionmaking skills

This requires a lot of other heuristics and probably really arbitrary hyperparameters and maybe a CNN makes more sense? we'll see but this can be implemented simply inside of Java (or honestly maybe python so we can take advantage of Google Colab and other infrastructure that makes training super easy e.g. pytorch, but this also means we would have to duplicate significant amounts of code for both implementations. lots to think about...)

- 11/18

After reading the OpenAI Five paper (Dota 2 AI) it seems that an LSTM would be the best solution here. In this case, it would be calibrated to eight players and have a 

