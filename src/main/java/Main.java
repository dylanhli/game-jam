
import zero.ui.Label;
import zero.ui.Button;
import zero.ui.TextField;
import zero.ui.Column;
import zero.App;

public class Main extends App
{
    int secretNumber = 6;

    @Override
    public void settings()
    {
        padding(20);
    }

    public void setup()
    {
        Label title = new Label("Number Guessing Game");

        Label instructions = new Label(
            "I'm thinking of a number between 1 and 10."
        );

        TextField guessInput = new TextField();
        guessInput.setPromptText("Enter a number");

        Label feedback = new Label(" ");

        Button guessButton = new Button("Guess");

        guessButton.onClick(() ->
        {
            try
            {
                int guess = Integer.parseInt(guessInput.getText());

                if (guess == secretNumber)
                {
                    feedback.setText("Correct!");
                }
                else if (guess > secretNumber)
                {
                    feedback.setText("Too high! Try again.");
                }
                else
                {
                    feedback.setText("Too low! Try again.");
                }
            }
            catch (NumberFormatException e)
            {
                feedback.setText("Enter a number");
            }
        });

        Column layout = new Column(
            15,
            title,
            instructions,
            guessInput,
            guessButton,
            feedback
        );

        show(layout);
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
