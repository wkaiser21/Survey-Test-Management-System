import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Test extends Survey implements Serializable {

    private static final long serialVersionUID = 1L;
    private List<ResponseCorrectAnswer> correctAnswers;

    public Test(String newName) {
        super(newName);
        correctAnswers = new ArrayList<>();
    }

    public List<ResponseCorrectAnswer> getCorrectAnswers() {
        return correctAnswers;
    }

    public void addCorrectAnswer(String newAnswer) {
        ResponseCorrectAnswer responseCorrectAnswer = new ResponseCorrectAnswer();
        responseCorrectAnswer.addCorrectAnswer(newAnswer);
        correctAnswers.add(responseCorrectAnswer);
    }

    @Override
    public void createTrueFalse() {
        TrueFalse trueFalse = new TrueFalse();
        trueFalse.setQuestionType("True/False");
        System.out.println("Enter the prompt for your True/False question:");
        String questionPrompt = Input.readNonEmptyStringUserPrompt(trueFalse.getQuestionType());
        trueFalse.setQuestionPrompt(questionPrompt);
        System.out.println("Enter the correct choice, T or F");
        String correctAnswer = Input.readTrueOrFalseCharacter();
        addCorrectAnswer(correctAnswer);
        questions.add(trueFalse);
        questionCount++;
    }

    @Override
    public void createMultipleChoice() {
        MultipleChoice multipleChoice = new MultipleChoice();
        multipleChoice.setQuestionType("multiple-choice");
        System.out.println("Enter the prompt for your multiple-choice question:");
        String questionPrompt = Input.readNonEmptyStringUserPrompt(multipleChoice.getQuestionType());
        multipleChoice.setQuestionPrompt(questionPrompt);
        System.out.println("Enter the number of choices for your multiple-choice question.");
        int choiceAmount = Input.readIntInRange(1,20);
        char choiceLetter = 'A';
        for (int i = 1; i <= choiceAmount; i++) {
            System.out.println("Enter choice " + choiceLetter);
            String choice = Input.readNonEmptyString();
            multipleChoice.addAnswerChoice(choice);
            choiceLetter++;
        }
        System.out.println("Enter the number of answers allowed for this question.");
        int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
        multipleChoice.setExpectedAnswerAmount(expectedAnswerAmount);
        ResponseCorrectAnswer responseCorrectAnswer = new ResponseCorrectAnswer();
        for (int i = 1; i <= expectedAnswerAmount; i++) {
            System.out.println("Enter correct choice #" + i);
            String correctChoice = Input.readSingleCharacter();
            responseCorrectAnswer.addCorrectAnswer(correctChoice);
        }
        correctAnswers.add(responseCorrectAnswer);
        questions.add(multipleChoice);
        questionCount++;
    }

    @Override
    public void createShortAnswer() {
        ShortAnswer shortAnswer = new ShortAnswer();
        shortAnswer.setQuestionType("short-answer");
        System.out.println("Enter the prompt for your short-answer question:");
        String questionPrompt = Input.readNonEmptyStringUserPrompt(shortAnswer.getQuestionType());
        shortAnswer.setQuestionPrompt(questionPrompt);
        System.out.println("Enter the number of answers allowed for this question.");
        int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
        shortAnswer.setExpectedAnswerAmount(expectedAnswerAmount);
        System.out.println("What would you like the character limit to be for an answer?");
        int charLimit = Input.readIntInRange(1, 20);
        shortAnswer.setCharacterLimit(charLimit);
        ResponseCorrectAnswer responseCorrectAnswer = new ResponseCorrectAnswer();
        for (int i = 1; i <= expectedAnswerAmount; i++) {
            System.out.println("Enter correct choice #" + i);
            String correctChoice = Input.readShortAnswerLimit(charLimit);
            responseCorrectAnswer.addCorrectAnswer(correctChoice);
        }
        correctAnswers.add(responseCorrectAnswer);
        questions.add(shortAnswer);
        questionCount++;
    }

    @Override
    public void createEssay() {
        Essay essay = new Essay();
        essay.setQuestionType("essay");
        System.out.println("Enter the prompt for your essay question:");
        String questionPrompt = Input.readNonEmptyStringUserPrompt(essay.getQuestionType());
        essay.setQuestionPrompt(questionPrompt);
        System.out.println("Enter the number of answers allowed for this question.");
        int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
        essay.setExpectedAnswerAmount(expectedAnswerAmount);
        ResponseCorrectAnswer responseCorrectAnswer = new ResponseCorrectAnswer();
        for (int i = 1; i <= expectedAnswerAmount; i++) {
            System.out.println("Enter correct choice #" + i);
            String correctChoice = Input.readNonEmptyString();
            responseCorrectAnswer.addCorrectAnswer(correctChoice);
        }
        correctAnswers.add(responseCorrectAnswer);
        questions.add(essay);
        questionCount++;
    }

    @Override
    public void createValidDate() {
        ValidDate validDate = new ValidDate();
        validDate.setQuestionType("date");
        System.out.println("Enter the prompt for your date question:");
        String questionPrompt = Input.readNonEmptyStringUserPrompt(validDate.getQuestionType());
        validDate.setQuestionPrompt(questionPrompt);
        System.out.println("Enter the number of answers allowed for this question.");
        int expectedAnswerAmount = Input.readValidIntForAnswerAmount();
        validDate.setExpectedAnswerAmount(expectedAnswerAmount);
        ResponseCorrectAnswer responseCorrectAnswer = new ResponseCorrectAnswer();
        for (int i = 1; i <= expectedAnswerAmount; i++) {
            System.out.println("Enter correct choice #" + i);
            String correctChoice = Input.readValidDate();
            responseCorrectAnswer.addCorrectAnswer(correctChoice);
        }
        correctAnswers.add(responseCorrectAnswer);
        questions.add(validDate);
        questionCount++;
    }

    @Override
    public void createMatching() {
        Matching matching = new Matching();
        matching.setQuestionType("matching");
        System.out.println("Enter the prompt for your matching question:");
        String questionPrompt = Input.readNonEmptyStringUserPrompt(matching.getQuestionType());
        matching.setQuestionPrompt(questionPrompt);
        System.out.println("Enter the number of pairs for your matching choices.");
        int choiceAmount = Input.readIntInRange(1,10);
        matching.setNumberOfPairs(choiceAmount);
        char questionLetter = 'A';
        for (int i = 1; i <= choiceAmount; i++) {
            System.out.println("Enter left side choice " + questionLetter);
            String choice = Input.readNonEmptyString();
            matching.addLeftSideAnswerChoice(choice);
            questionLetter++;
        }
        for (int i = 1; i <= choiceAmount; i++) {
            System.out.println("Enter right side choice #" + i);
            String choice = Input.readNonEmptyString();
            matching.addRightSideAnswerChoice(choice);
        }
        ResponseCorrectAnswer responseCorrectAnswer = new ResponseCorrectAnswer();
        List<String> matches = new ArrayList<>();
        for (int i = 1; i <= matching.getNumberOfPairs(); i++) {
            System.out.println("Enter correct choice #" + i);
            String correctChoice = Input.readMatchingQuestionCombo();
            matches.add(correctChoice);
        }
        String finalResponse = String.join(", ", matches);
        responseCorrectAnswer.addCorrectAnswer(finalResponse);
        correctAnswers.add(responseCorrectAnswer);
        questions.add(matching);
        questionCount++;
    }

    public void displayWithCorrectAnswers() {
        int i = 1;
        int correctAnswerIndex = 0;
        for (Question question : questions) {
            System.out.println("\n" + i + ") ");
            question.display();
            i++;
            if (correctAnswers.get(correctAnswerIndex).getCorrectAnswers().size() == 1) {
                System.out.println("The correct answer is " + correctAnswers.get(correctAnswerIndex).getCorrectAnswers().get(0));
            }
            else {
                String allCorrectAnswers = String.join(", ", correctAnswers.get(correctAnswerIndex).getCorrectAnswers());
                System.out.println("The correct answers are " + allCorrectAnswers);
            }
            correctAnswerIndex++;
        }
    }

    @Override
    public void modify() {
        display();
        System.out.println("What question do you wish to modify?");
        int questionCount = questions.size();
        int index = Input.readIntInRange(1, questionCount);
        Question questionToModify = questions.get(index - 1);
        questionToModify.modifyQuestion();
        if (correctAnswers.get(index - 1).getCorrectAnswers().size() == 1) {
            System.out.println("Current correct answer is: " + correctAnswers.get(index - 1).getCorrectAnswers().get(0));
        }
        else {
            String allCorrectAnswers = String.join(", ", correctAnswers.get(index - 1).getCorrectAnswers());
            System.out.println("Current correct answers are: " + allCorrectAnswers);
        }
        System.out.println("Would you like to modify the correct answer(s)?");
        String userChoice = Input.readYesOrNo();
        if (userChoice.equalsIgnoreCase("yes")) {
            List<String> newCorrectAnswersList = new ArrayList<>();
            for (int i = 0; i < questionToModify.getExpectedAnswerAmount(); i++) {
                String newAnswer = "";
                System.out.println("Enter a new correct answer:");
                switch (questionToModify.getQuestionType()) {
                    case "True/False":
                        newAnswer = Input.readTrueOrFalseCharacter();
                        break;
                    case "multiple-choice":
                        newAnswer = Input.readSingleCharacter();
                        break;
                    case "short-answer":
                        newAnswer = Input.readShortAnswerLimit(20);
                        break;
                    case "essay":
                        newAnswer = Input.readNonEmptyString();
                        break;
                    case "date":
                        newAnswer = Input.readValidDate();
                        break;
                    case "matching":
                        newAnswer = Input.readMatchingQuestionCombo();
                        break;
                }
                newCorrectAnswersList.add(newAnswer);
            }
            correctAnswers.get(index - 1).setCorrectAnswers(newCorrectAnswersList);
            System.out.println("Correct answers have been updated!");
        } else {
            System.out.println("No change made to any correct answers.");
        }
    }

    public void grade() {
        if (responseSets.isEmpty()) {
            System.out.println("No response sets available to grade.");
        } else {
            System.out.println("\nSelect an existing response set:");
            int i = 1;
            for (ResponseSet responseSet : responseSets) {
                System.out.println(i + ") " + responseSet.getName());
                i++;
            }
            int responseSetIndex = Input.readIntInRange(1, responseSets.size());
            responseSetIndex--;
            ResponseSet selectedResponseSet = responseSets.get(responseSetIndex);

            double pointsPossible = 100.00;
            double pointsPerQuestion = pointsPossible / questions.size();
            double earnedScore = 0.00;
            int essayCount = 0;
            double autoGradablePoints;

            List<ResponseCorrectAnswer> userResponsesList = selectedResponseSet.getResponses();
            List<ResponseCorrectAnswer> correctAnswersList = correctAnswers;

            for (int j = 0; j < userResponsesList.size(); j++) {
                ResponseCorrectAnswer userResponse = userResponsesList.get(j);
                ResponseCorrectAnswer correctAnswer = correctAnswersList.get(j);

                if (compare(userResponse, correctAnswer) && !(questions.get(j).getClass() == Essay.class)) {
                    earnedScore += pointsPerQuestion;
                } else if (questions.get(j).getClass() == Essay.class){
                    essayCount++;
                }
            }
            autoGradablePoints = pointsPossible - (pointsPerQuestion * essayCount);

            earnedScore = Math.round(earnedScore);
            autoGradablePoints = Math.round(autoGradablePoints);

            if (essayCount == 0) {
                System.out.println("\nYou received a " + (int)earnedScore + " on the test. The test was worth 100 points.");
            } else {
                if (essayCount == 1) {
                    System.out.println("\nYou received a " + (int)earnedScore + " on the test. The test was worth 100 points, but only " + (int)autoGradablePoints + " of\n" +
                            "those points could be auto graded because there was 1 essay question.");
                } else {
                    System.out.println("\nYou received a " + (int)earnedScore + " on the test. The test was worth 100 points, but only " + (int)autoGradablePoints + " of\n" +
                            "those points could be auto graded because there were " + essayCount + " essay questions.");
                }
            }
        }
    }

    public boolean compare(ResponseCorrectAnswer userResponse, ResponseCorrectAnswer correctAnswer) {
        List<String> userResponses = userResponse.getResponses();
        List<String> correctResponses = correctAnswer.getCorrectAnswers();

        if (userResponses.size() != correctResponses.size()) {
            return false;
        }

        for (int i = 0; i < userResponses.size(); i++) {
            String userResponseString = userResponses.get(i);
            String correctAnswerString = correctResponses.get(i);

            if (!userResponseString.equals(correctAnswerString)) {
                return false;
            }
        }
        return true;
    }

}
