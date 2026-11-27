/*
 *  TakeQuizFrame.java
 *
 *  Rev 2
 *
 *  27/11/2026
 *
 *  @author Michal Szaroma, 24334511
 */
package ca.scamshield.quiz;

import ca.scamshield.ScamShieldStyle;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;

/*
 *  take quiz screen
 *  user types a name, picks a topic and gets up to 5 random questions
 *  after each answer it says right or wrong and why
 *  at the end the attempt is saved to the score history
 */
public class TakeQuizFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TakeQuizFrame.class.getName());
    private QuestionBank bank = new QuestionBank();       // all saved questions
    private ScoreHistory history = new ScoreHistory();    // where finished quizzes are saved
    private ArrayList<Question> quizQuestions = new ArrayList<>();   // the questions for this quiz
    private JRadioButton[] optionButtons;                 // the four answer buttons
    private int current;                                  // which question is showing (0 = first)
    private int score;
    private String playerName;
    private String topic;
    private static final int MAX_QUESTIONS = 5;           // final = can't be changed, 5 questions per quiz

    public TakeQuizFrame() {
        ScamShieldStyle.applyPage(this);     // must come BEFORE initComponents()
        initComponents();

        ScamShieldStyle.replaceHeader(pnlHeader, "Awareness Quiz",
                "Take Quiz", "Answer questions and see how you score");
        ScamShieldStyle.replaceFooter(pnlFooter, "Awareness Quiz", "Take Quiz");

        ScamShieldStyle.styleBox(pnlStart, "Start");
        ScamShieldStyle.styleBox(pnlQuestion, "Question 1 of 5");

        ScamShieldStyle.stylePrimaryButton(btnSubmit);
        for (javax.swing.JButton b : new javax.swing.JButton[]{btnStart, btnNext, btnBack}) {
            ScamShieldStyle.styleButton(b);
        }
        txtName.setBorder(ScamShieldStyle.fieldBorder());
        lblScore.setForeground(ScamShieldStyle.LOGO_BLUE);
        // see-through radio buttons so the white box shows behind them
        for (javax.swing.JRadioButton r : new javax.swing.JRadioButton[]{rdoOptionA, rdoOptionB, rdoOptionC, rdoOptionD}) {
            r.setOpaque(false);
            r.setFont(ScamShieldStyle.LABEL_FONT);
        }
        // put the 4 buttons in an array so I can loop through them
        optionButtons = new JRadioButton[]{rdoOptionA, rdoOptionB, rdoOptionC, rdoOptionD};
        lblScore.setText("Score: 0 / 0");
        showWaiting("Enter your name, choose a topic and press Start.");
        ScamShieldStyle.finishFrame(this);
    }

    /**
     * before a quiz starts (or after it ends): message only, no answers to click
     */
    private void showWaiting(String message) {
        ScamShieldStyle.styleBox(pnlQuestion, "Question");
        lblQuestionText.setText("<html>" + message + "</html>");
        for (JRadioButton b : optionButtons) {
            b.setVisible(false);
        }
        btnSubmit.setEnabled(false);
        btnNext.setEnabled(false);
        btnNext.setText("Next");
    }

    /**
     * shows current question and its answers
     */
    private void showQuestion() {
        Question q = quizQuestions.get(current);
        ScamShieldStyle.styleBox(pnlQuestion, "Question " + (current + 1) + " of " + quizQuestions.size());
        lblQuestionText.setText("<html>" + q.getQuestionText() + "</html>");   // <html> lets long text wrap

        // polymorphism: each question type gives its own options (4 or 2)
        String[] options = q.getOptions();
        grpOptions.clearSelection();       // untick the answer from the last question
        for (int i = 0; i < optionButtons.length; i++) {
            if (i < options.length) {
                optionButtons[i].setText(options[i]);
                optionButtons[i].setVisible(true);
            } else {
                optionButtons[i].setVisible(false);    // e.g. True/False only needs two buttons
            }
        }
        btnSubmit.setEnabled(true);
        btnNext.setEnabled(false);
        btnNext.setText("Next");
    }

    /**
     * saves attempt and shows the final score
     */
    private void finishQuiz() {
        QuizAttempt attempt = new QuizAttempt(playerName, topic, score, quizQuestions.size());
        history.addAttempt(attempt);    // added to the ArrayList and saved to scores.dat

        JOptionPane.showMessageDialog(this, "Quiz finished, " + playerName + "!\n"
                + "You scored " + score + " out of " + quizQuestions.size()
                + " (" + attempt.getPercentage() + "%).");
        showWaiting("Well done! Press Start to try again, or check Score History.");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     *
     * (NetBeans writes this from the Design view - all my buttons, labels and boxes)
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        grpOptions = new javax.swing.ButtonGroup();
        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        pnlFooter = new javax.swing.JPanel();
        lblFooter = new javax.swing.JLabel();
        pnlForm = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        pnlStart = new javax.swing.JPanel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblQuizTopic = new javax.swing.JLabel();
        cmbQuizTopic = new javax.swing.JComboBox<>();
        btnStart = new javax.swing.JButton();
        pnlQuestion = new javax.swing.JPanel();
        lblQuestionText = new javax.swing.JLabel();
        rdoOptionA = new javax.swing.JRadioButton();
        rdoOptionB = new javax.swing.JRadioButton();
        rdoOptionC = new javax.swing.JRadioButton();
        rdoOptionD = new javax.swing.JRadioButton();
        btnSubmit = new javax.swing.JButton();
        btnNext = new javax.swing.JButton();
        lblScore = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Scam Shield - Take Quiz");

        pnlHeader.setBackground(new java.awt.Color(30, 58, 95));
        pnlHeader.setPreferredSize(new java.awt.Dimension(800, 90));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Take Quiz");
        lblTitle.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 0, 0));
        pnlHeader.add(lblTitle, java.awt.BorderLayout.CENTER);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(200, 215, 235));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("Answer questions and see how you score");
        lblSubtitle.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 12, 0));
        pnlHeader.add(lblSubtitle, java.awt.BorderLayout.SOUTH);

        pnlFooter.setBackground(new java.awt.Color(30, 58, 95));
        pnlFooter.setPreferredSize(new java.awt.Dimension(800, 40));
        pnlFooter.setLayout(new java.awt.BorderLayout());

        lblFooter.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblFooter.setForeground(new java.awt.Color(200, 215, 235));
        lblFooter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFooter.setText("SDG 16 - Peace, Justice and Strong Institutions");
        pnlFooter.add(lblFooter, java.awt.BorderLayout.CENTER);

        pnlForm.setOpaque(false);
        pnlForm.setLayout(new java.awt.GridBagLayout());

        btnBack.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnBack.setText("Back");
        btnBack.setFocusPainted(false);
        btnBack.setPreferredSize(new java.awt.Dimension(120, 35));
        btnBack.addActionListener(this::btnBackActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 10, 10, 0);
        pnlForm.add(btnBack, gridBagConstraints);

        pnlStart.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Start", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(30, 58, 95))); // NOI18N
        pnlStart.setOpaque(false);
        pnlStart.setLayout(new java.awt.GridBagLayout());

        lblName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblName.setText("Name:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 10, 6, 0);
        pnlStart.add(lblName, gridBagConstraints);

        txtName.setMinimumSize(new java.awt.Dimension(180, 28));
        txtName.setPreferredSize(new java.awt.Dimension(180, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 10, 6, 0);
        pnlStart.add(txtName, gridBagConstraints);

        lblQuizTopic.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblQuizTopic.setText("Topic:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 10, 6, 0);
        pnlStart.add(lblQuizTopic, gridBagConstraints);

        cmbQuizTopic.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbQuizTopic.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Phishing", "Phone Scams", "Passwords", "Fake Websites", " " }));
        cmbQuizTopic.setPreferredSize(new java.awt.Dimension(150, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 10, 6, 0);
        pnlStart.add(cmbQuizTopic, gridBagConstraints);

        btnStart.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnStart.setText("Start");
        btnStart.setPreferredSize(new java.awt.Dimension(90, 30));
        btnStart.addActionListener(this::btnStartActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 10, 6, 0);
        pnlStart.add(btnStart, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 10, 4, 10);
        pnlForm.add(pnlStart, gridBagConstraints);

        pnlQuestion.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Question 1 of 5", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(30, 58, 95))); // NOI18N
        pnlQuestion.setOpaque(false);
        pnlQuestion.setLayout(new java.awt.GridBagLayout());

        lblQuestionText.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblQuestionText.setText("<html>An email asks you to confirm your bank password. What should you do?</html>");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 10, 10);
        pnlQuestion.add(lblQuestionText, gridBagConstraints);

        grpOptions.add(rdoOptionA);
        rdoOptionA.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdoOptionA.setText("Reply with your password");
        rdoOptionA.setFocusPainted(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 20, 4, 10);
        pnlQuestion.add(rdoOptionA, gridBagConstraints);

        grpOptions.add(rdoOptionB);
        rdoOptionB.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdoOptionB.setText("Click the link to check your account");
        rdoOptionB.setFocusPainted(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 20, 4, 10);
        pnlQuestion.add(rdoOptionB, gridBagConstraints);

        grpOptions.add(rdoOptionC);
        rdoOptionC.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdoOptionC.setText("Delete it and contact the bank directly");
        rdoOptionC.setFocusPainted(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 20, 4, 10);
        pnlQuestion.add(rdoOptionC, gridBagConstraints);

        grpOptions.add(rdoOptionD);
        rdoOptionD.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdoOptionD.setText("Forward it to a friend");
        rdoOptionD.setFocusPainted(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 20, 4, 10);
        pnlQuestion.add(rdoOptionD, gridBagConstraints);

        btnSubmit.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSubmit.setText("Submit Answer");
        btnSubmit.setPreferredSize(new java.awt.Dimension(140, 30));
        btnSubmit.addActionListener(this::btnSubmitActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 10, 0);
        pnlQuestion.add(btnSubmit, gridBagConstraints);

        btnNext.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnNext.setText("Next");
        btnNext.setPreferredSize(new java.awt.Dimension(90, 30));
        btnNext.addActionListener(this::btnNextActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 10, 10);
        pnlQuestion.add(btnNext, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 10, 4, 10);
        pnlForm.add(pnlQuestion, gridBagConstraints);

        lblScore.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblScore.setForeground(new java.awt.Color(30, 58, 95));
        lblScore.setText("Score: 0 / 5");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 10, 10);
        pnlForm.add(lblScore, gridBagConstraints);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlFooter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, 458, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlFooter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        setBounds(0, 0, 814, 608);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // back to the quiz menu
        new QuizMenuFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStartActionPerformed
        // need a name first, it gets saved with the score
        playerName = txtName.getText().trim();
        if (playerName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name first.");
            return;
        }
        topic = (String) cmbQuizTopic.getSelectedItem();

        quizQuestions = bank.searchByTopic(topic);    // questions for the chosen topic
        if (quizQuestions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "There are no questions for this topic yet.");
            return;
        }
        Collections.shuffle(quizQuestions);           // random order every time
        // keep only the first 5, remove from the end until it fits
        while (quizQuestions.size() > MAX_QUESTIONS) {
            quizQuestions.remove(quizQuestions.size() - 1);
        }

        // start from the first question with 0 points
        current = 0;
        score = 0;
        lblScore.setText("Score: 0 / " + quizQuestions.size());
        showQuestion();
    }//GEN-LAST:event_btnStartActionPerformed

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
        // find which answer is ticked (hidden buttons are skipped)
        String chosen = null;
        for (JRadioButton b : optionButtons) {
            if (b.isVisible() && b.isSelected()) {
                chosen = b.getText();
            }
        }
        if (chosen == null) {
            JOptionPane.showMessageDialog(this, "Please choose an answer.");
            return;
        }

        Question q = quizQuestions.get(current);
        if (q.checkAnswer(chosen)) {                  // polymorphism again, each type checks its own way
            score++;
            JOptionPane.showMessageDialog(this, "Correct!\n\n" + q.getExplanation());
        } else {
            JOptionPane.showMessageDialog(this, "Not quite. The correct answer is: "
                    + q.getCorrectAnswer() + "\n\n" + q.getExplanation());
        }
        lblScore.setText("Score: " + score + " / " + quizQuestions.size());

        btnSubmit.setEnabled(false);                  // can't answer the same question twice
        btnNext.setEnabled(true);
        if (current == quizQuestions.size() - 1) {
            btnNext.setText("Finish");       // last question, so Next becomes Finish
        }
    }//GEN-LAST:event_btnSubmitActionPerformed

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
        // go to the next question, or finish if that was the last one
        current++;
        if (current < quizQuestions.size()) {
            showQuestion();
        } else {
            finishQuiz();
        }
    }//GEN-LAST:event_btnNextActionPerformed

    /**
     * NetBeans made this main, lets me run just this screen on its own for testing
     * the real app starts from ScamShield.java
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TakeQuizFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnStart;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JComboBox<String> cmbQuizTopic;
    private javax.swing.ButtonGroup grpOptions;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblQuestionText;
    private javax.swing.JLabel lblQuizTopic;
    private javax.swing.JLabel lblScore;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlFooter;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlQuestion;
    private javax.swing.JPanel pnlStart;
    private javax.swing.JRadioButton rdoOptionA;
    private javax.swing.JRadioButton rdoOptionB;
    private javax.swing.JRadioButton rdoOptionC;
    private javax.swing.JRadioButton rdoOptionD;
    private javax.swing.JTextField txtName;
    // End of variables declaration//GEN-END:variables
}
