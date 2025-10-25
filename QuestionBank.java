// Created by Wong Shan Yan
// Tested by Danial, Jason, Hannah

import java.util.*;

/**
 * QuestionBank class provides collections of quiz questions focused on social awareness topics.
 * This class contains static methods that return lists of different question types:
 * - Multiple Choice Questions (MCQ)
 * - True or False Questions (TorF)
 * 
 * All questions are designed to test understanding of empathy, respect, community building,
 * and social responsibility concepts.
 */
public class QuestionBank {
    
    /**
     * Creates and returns a list of Multiple Choice Questions (MCQ) about social awareness.
     * Each MCQ contains:
     * - A question string
     * - An array of 4 possible answers
     * - The correct answer string
     * 
     * @return List<MCQ> containing 60 multiple choice questions covering topics like:
     *         empathy, respect, community building, cultural awareness, and social responsibility
     */
    public static List<MCQ> getMCQQuestions() {
        // Initialize empty list to store MCQ questions
        List<MCQ> list = new ArrayList<>();
        
        // ========== ORIGINAL MCQ QUESTIONS (44 questions) ==========
        // These questions focus on basic social awareness concepts
        
        // Questions about empathy and understanding others
        list.add(new MCQ("Key aspect of social awareness?", new String[]{"Empathy","Talking","Judgment","Isolation"}, "Empathy"));
        list.add(new MCQ("Empathy means:", new String[]{"Coldness","Understanding","Ignoring","Yelling"}, "Understanding"));
        list.add(new MCQ("To show empathy you:", new String[]{"Listen","Shout","Ignore","Judge"}, "Listen"));
        list.add(new MCQ("Bullying shows lack of:", new String[]{"Empathy","Noise","Energy","Anger"}, "Empathy"));
        list.add(new MCQ("Active listening =", new String[]{"Empathy","Anger","Noise","Judgment"}, "Empathy"));
        list.add(new MCQ("Caring for others =", new String[]{"Empathy","Silence","Noise","Judgment"}, "Empathy"));
        
        // Questions about awareness and understanding social issues
        list.add(new MCQ("Helps understand social issues:", new String[]{"Bias","Awareness","Anger","Silence"}, "Awareness"));
        list.add(new MCQ("Shows social awareness:", new String[]{"Ignoring","Helping","Shouting","Mocking"}, "Helping"));
        list.add(new MCQ("Social awareness means:", new String[]{"Respecting others","Focusing self","Judging","Avoiding people"}, "Respecting others"));
        list.add(new MCQ("Discrimination is reduced by:", new String[]{"Awareness","Silence","Hate","Bias"}, "Awareness"));
        list.add(new MCQ("To show awareness you:", new String[]{"Listen","Judge quickly","Ignore","Yell"}, "Listen"));
        list.add(new MCQ("Promoting respect means:", new String[]{"Awareness","Bias","Hate","Fear"}, "Awareness"));
        list.add(new MCQ("Conflict can be reduced by:", new String[]{"Awareness","Noise","Hate","Fear"}, "Awareness"));
        list.add(new MCQ("Awareness reminds us to:", new String[]{"Be kind","Shout","Hate","Ignore"}, "Be kind"));
        list.add(new MCQ("Respecting culture shows:", new String[]{"Awareness","Bias","Hate","Noise"}, "Awareness"));
        
        // Questions about volunteering and helping others
        list.add(new MCQ("Volunteering improves:", new String[]{"Wealth","Skills","Privacy","Noise"}, "Skills"));
        list.add(new MCQ("Helping others is:", new String[]{"Selfless","Mean","Illegal","Noisy"}, "Selfless"));
        list.add(new MCQ("Show kindness by:", new String[]{"Helping","Ignoring","Judging","Shouting"}, "Helping"));
        
        // Questions about listening and communication
        list.add(new MCQ("Active listening is:", new String[]{"Talking","Listening","Judging","Ignoring"}, "Listening"));
        list.add(new MCQ("Listening gives:", new String[]{"Connection","Noise","Judgment","Fear"}, "Connection"));
        list.add(new MCQ("To respect others you:", new String[]{"Listen","Interrupt","Judge","Shout"}, "Listen"));
        list.add(new MCQ("Teach empathy by:", new String[]{"Listening","Judging","Silence","Shouting"}, "Listening"));
        
        // Questions about respect and relationships
        list.add(new MCQ("Respecting opinions leads to:", new String[]{"Conflict","Connection","Isolation","Arguing"}, "Connection"));
        list.add(new MCQ("Being socially aware builds:", new String[]{"Conflict","Respect","Fear","Noise"}, "Respect"));
        list.add(new MCQ("Good social awareness =", new String[]{"Respect","Hate","Noise","Anger"}, "Respect"));
        list.add(new MCQ("Understanding feelings =", new String[]{"Trust","Hate","Noise","Bias"}, "Trust"));
        list.add(new MCQ("Good team environment = ", new String[]{"Respect","Isolation","Noise","Anger"}, "Respect"));
        list.add(new MCQ("Socially aware adults are:", new String[]{"Respectful","Rude","Angry","Selfish"}, "Respectful"));
        list.add(new MCQ("Ignoring others shows:", new String[]{"Disrespect","Connection","Trust","Kindness"}, "Disrespect"));
        
        // Questions about community and social responsibility
        list.add(new MCQ("Social issues include:", new String[]{"Litter","Kindness","Silence","Joke"}, "Litter"));
        list.add(new MCQ("Socially aware people are:", new String[]{"Empathetic","Rude","Selfish","Angry"}, "Empathetic"));
        list.add(new MCQ("Understanding others prevents:", new String[]{"Conflict","Kindness","Help","Teamwork"}, "Conflict"));
        list.add(new MCQ("Being kind helps:", new String[]{"Shouting","Teamwork","Isolation","Anger"}, "Teamwork"));
        list.add(new MCQ("Social responsibility could include:", new String[]{"Recycling","Littering","Waste","Wastewater"}, "Recycling"));
        list.add(new MCQ("Awareness builds:", new String[]{"Community","Isolation","Anger","Silence"}, "Community"));
        list.add(new MCQ("Empathy improves:", new String[]{"Relationships","Conflict","Hate","Isolation"}, "Relationships"));
        list.add(new MCQ("Community work shows:", new String[]{"Responsibility","Rudeness","Noise","Conflict"}, "Responsibility"));
        
        // Questions about inclusivity and diversity
        list.add(new MCQ("Promoting diversity means:", new String[]{"Inclusivity","Division","Bias","Silence"}, "Inclusivity"));
        list.add(new MCQ("Speak up for others is:", new String[]{"Courage","Rude","Loud","Hate"}, "Courage"));
        list.add(new MCQ("Open dialogue builds:", new String[]{"Connection","Conflict","Silence","Fear"}, "Connection"));
        list.add(new MCQ("Support reduces:", new String[]{"Isolation","Connection","Happiness","Unity"}, "Isolation"));
        list.add(new MCQ("Treating everyone fairly = ", new String[]{"Equality","Silence","Bias","Judgment"}, "Equality"));
        list.add(new MCQ("Open minds =", new String[]{"Inclusivity","Noise","Anger","Bias"}, "Inclusivity"));
        list.add(new MCQ("Raise voice for justice :", new String[]{"Empower","Ignore","Silence","Same"}, "Empower"));
        
        // ========== ADDITIONAL MCQ QUESTIONS (30 questions) ==========
        // These questions expand on social awareness topics with more complex scenarios
        
        // Community and unity questions
        list.add(new MCQ("What builds strong communities?", new String[]{"Division","Unity","Isolation","Competition"}, "Unity"));
        list.add(new MCQ("Community gardens promote:", new String[]{"Cooperation","Competition","Isolation","Conflict"}, "Cooperation"));
        list.add(new MCQ("Good citizenship includes:", new String[]{"Civic participation","Selfishness","Isolation","Complaints"}, "Civic participation"));
        list.add(new MCQ("Community service teaches:", new String[]{"Civic duty","Personal gain","Social status","Material rewards"}, "Civic duty"));
        
        // Cultural awareness and sensitivity questions
        list.add(new MCQ("Cultural sensitivity involves:", new String[]{"Learning","Assuming","Stereotyping","Avoiding"}, "Learning"));
        list.add(new MCQ("Cross-cultural friendship requires:", new String[]{"Open-mindedness","Assumptions","Stereotypes","Prejudice"}, "Open-mindedness"));
        list.add(new MCQ("Celebrating differences promotes:", new String[]{"Harmony","Conflict","Confusion","Separation"}, "Harmony"));
        
        // Emotional intelligence and interpersonal skills questions
        list.add(new MCQ("When someone is upset, you should:", new String[]{"Mock them","Comfort them","Ignore them","Blame them"}, "Comfort them"));
        list.add(new MCQ("A good friend would:", new String[]{"Support you","Criticize you","Abandon you","Compete with you"}, "Support you"));
        list.add(new MCQ("When you make a mistake:", new String[]{"Apologize","Blame others","Hide it","Make excuses"}, "Apologize"));
        list.add(new MCQ("When someone needs help:", new String[]{"Offer assistance","Walk away","Laugh at them","Ignore them"}, "Offer assistance"));
        list.add(new MCQ("When someone shares problems:", new String[]{"Listen actively","Give quick advice","Change subject","Walk away"}, "Listen actively"));
        list.add(new MCQ("Emotional intelligence helps:", new String[]{"Relationship building","Social isolation","Personal conflict","Communication breakdown"}, "Relationship building"));
        
        // Conflict resolution and communication questions
        list.add(new MCQ("When facing disagreement:", new String[]{"Discuss calmly","Argue loudly","Walk away","Get angry"}, "Discuss calmly"));
        list.add(new MCQ("When conflict arises:", new String[]{"Seek solutions","Escalate tension","Blame others","Give up"}, "Seek solutions"));
        list.add(new MCQ("Prejudice can be overcome by:", new String[]{"Education","Avoidance","Anger","Silence"}, "Education"));
        
        // Social responsibility and civic engagement questions
        list.add(new MCQ("Environmental awareness shows:", new String[]{"Responsibility","Selfishness","Carelessness","Indifference"}, "Responsibility"));
        list.add(new MCQ("Helping elderly people shows:", new String[]{"Compassion","Weakness","Boredom","Duty"}, "Compassion"));
        list.add(new MCQ("Charitable giving shows:", new String[]{"Generosity","Showing off","Waste","Foolishness"}, "Generosity"));
        list.add(new MCQ("Acts of kindness create:", new String[]{"Positive ripples","Negative energy","Confusion","Problems"}, "Positive ripples"));
        list.add(new MCQ("Sustainable living shows:", new String[]{"Future thinking","Present focus only","Past dwelling","No planning"}, "Future thinking"));
        
        // Digital citizenship and modern social issues questions
        list.add(new MCQ("Social media should be used for:", new String[]{"Positive connection","Cyberbullying","Spreading rumors","Personal attacks"}, "Positive connection"));
        list.add(new MCQ("Digital citizenship includes:", new String[]{"Online responsibility","Unlimited freedom","Anonymous behavior","Careless posting"}, "Online responsibility"));
        list.add(new MCQ("When you witness bullying:", new String[]{"Speak up","Join in","Record it","Walk away"}, "Speak up"));
        
        // Global awareness and justice questions
        list.add(new MCQ("Building bridges means:", new String[]{"Connecting people","Destroying relationships","Creating barriers","Avoiding contact"}, "Connecting people"));
        list.add(new MCQ("Social justice means:", new String[]{"Fair treatment","Preferential treatment","No treatment","Harsh treatment"}, "Fair treatment"));
        list.add(new MCQ("Global citizenship involves:", new String[]{"Worldwide perspective","Local focus only","National pride only","Personal interests only"}, "Worldwide perspective"));
        list.add(new MCQ("Mental health awareness helps:", new String[]{"Reduce stigma","Create fear","Spread rumors","Cause worry"}, "Reduce stigma"));
        
        // Peer influence and personal development questions
        list.add(new MCQ("Peer pressure should be:", new String[]{"Resisted if negative","Always followed","Ignored completely","Feared always"}, "Resisted if negative"));
        list.add(new MCQ("Inclusive language:", new String[]{"Welcomes everyone","Excludes people","Confuses others","Hurts feelings"}, "Welcomes everyone"));
        
        // Return the complete list of MCQ questions
        return list;
    }
    
    /**
     * Creates and returns a list of True or False Questions about social awareness.
     * Each TorF question contains:
     * - A statement to evaluate
     * - The correct answer ("True" or "False")
     * 
     * @return List<TorF> containing 96 true/false questions covering topics like:
     *         empathy, respect, community values, diversity, and social responsibility
     */
    public static List<TorF> getTorFQuestions() {
        // Initialize empty list to store True/False questions
        List<TorF> list = new ArrayList<>();
        
        // ========== ORIGINAL TRUE/FALSE QUESTIONS (46 questions) ==========
        // These questions test basic understanding of social awareness principles
        
        // Questions about empathy and listening (TRUE statements)
        list.add(new TorF("Listening builds empathy.", "True"));
        list.add(new TorF("Supporting friends shows awareness.", "True"));
        list.add(new TorF("Honesty supports trust.", "True"));
        list.add(new TorF("Compassion fosters empathy.", "True"));
        list.add(new TorF("Active listening shows respect.", "True"));
        list.add(new TorF("Supporting shows empathy.", "True"));
        
        // Questions about empathy and listening (FALSE statements)
        list.add(new TorF("Empathy creates conflict.", "False"));
        list.add(new TorF("Shouting shows empathy.", "False"));
        list.add(new TorF("Bullying shows empathy.", "False"));
        list.add(new TorF("Yelling shows empathy.", "False"));
        list.add(new TorF("Empathy creates conflict.", "False")); // Note: This is a duplicate
        
        // Questions about respect and community building (TRUE statements)
        list.add(new TorF("Respect helps communities.", "True"));
        list.add(new TorF("Kindness builds community.", "True"));
        list.add(new TorF("Cultural respect matters.", "True"));
        list.add(new TorF("Teamwork needs awareness.", "True"));
        list.add(new TorF("Open dialogue helps unity.", "True"));
        list.add(new TorF("Helping strangers is kind.", "True"));
        list.add(new TorF("Inclusivity promotes respect.", "True"));
        list.add(new TorF("Fairness builds trust.", "True"));
        list.add(new TorF("Patience shows awareness.", "True"));
        list.add(new TorF("Understanding others heals.", "True"));
        list.add(new TorF("Sharing promotes kindness.", "True"));
        list.add(new TorF("Listening supports peace.", "True"));
        list.add(new TorF("Awareness brings change.", "True"));
        list.add(new TorF("Caring about others matters.", "True"));
        
        // Questions about negative behaviors (FALSE statements)
        list.add(new TorF("Ignoring issues builds unity.", "False"));
        list.add(new TorF("Judging builds understanding.", "False"));
        list.add(new TorF("Silence always shows respect.", "False"));
        list.add(new TorF("Gossip helps social awareness.", "False"));
        list.add(new TorF("Discrimination is acceptable.", "False"));
        list.add(new TorF("Stealing shows awareness.", "False"));
        list.add(new TorF("Argument always helps learning.", "False"));
        list.add(new TorF("Bias is good for society.", "False"));
        list.add(new TorF("Disrespect shows social awareness.", "False"));
        list.add(new TorF("Isolation improves social skills.", "False"));
        list.add(new TorF("Ignoring feelings shows care.", "False"));
        list.add(new TorF("Mocking helps connection.", "False"));
        list.add(new TorF("Exclusion builds unity.", "False"));
        list.add(new TorF("Competition prevents cooperation.", "False"));
        list.add(new TorF("Rudeness shows respect.", "False"));
        list.add(new TorF("Bias helps inclusion.", "False"));
        list.add(new TorF("Silence always resolves conflict.", "False"));
        list.add(new TorF("Judging helps fairness.", "False"));
        
        // Questions about social awareness and positive behaviors (TRUE statements)
        list.add(new TorF("Awareness reduces bullying.", "True"));
        list.add(new TorF("Volunteering helps others.", "True"));
        list.add(new TorF("Judgment hurts relationships.", "True"));
        
        // ========== ADDITIONAL TRUE/FALSE QUESTIONS (50 questions) ==========
        // These questions cover more advanced social awareness concepts
        
        // Questions about diversity and inclusion (TRUE statements)
        list.add(new TorF("Diversity strengthens communities.", "True"));
        list.add(new TorF("All cultures have equal value.", "True"));
        list.add(new TorF("Everyone deserves basic human rights.", "True"));
        list.add(new TorF("Gender equality benefits society.", "True"));
        list.add(new TorF("Small acts of kindness matter.", "True"));
        list.add(new TorF("Accessibility benefits everyone.", "True"));
        list.add(new TorF("Cultural traditions should be preserved.", "True"));
        list.add(new TorF("Social justice is everyone's concern.", "True"));
        list.add(new TorF("Everyone has something valuable to contribute.", "True"));
        list.add(new TorF("Everyone benefits from inclusive communities.", "True"));
        list.add(new TorF("Multiculturalism weakens society.", "False"));
        
        // Questions about social media and technology (mixed answers)
        list.add(new TorF("Social media can spread awareness.", "True"));
        list.add(new TorF("Technology always improves relationships.", "False"));
        list.add(new TorF("Digital literacy is now essential.", "True"));
        list.add(new TorF("Social media activism is meaningless.", "False"));
        
        // Questions about learning and personal growth (TRUE statements)
        list.add(new TorF("Prejudice is learned behavior.", "True"));
        list.add(new TorF("Education can reduce poverty.", "True"));
        list.add(new TorF("Emotional intelligence can be developed.", "True"));
        list.add(new TorF("Personal growth requires self-reflection.", "True"));
        list.add(new TorF("Empathy can be taught.", "True"));
        list.add(new TorF("Civic education is important for democracy.", "True"));
        
        // Questions about harmful behaviors and misconceptions (FALSE statements)
        list.add(new TorF("Cyberbullying is harmless.", "False"));
        list.add(new TorF("Stereotypes are always accurate.", "False"));
        list.add(new TorF("Age discrimination is acceptable.", "False"));
        list.add(new TorF("Economic status determines worth.", "False"));
        list.add(new TorF("Homeless people choose their situation.", "False"));
        list.add(new TorF("Disability means inability.", "False"));
        list.add(new TorF("Religious differences cause all conflicts.", "False"));
        list.add(new TorF("Apologizing shows weakness.", "False"));
        list.add(new TorF("Social change happens overnight.", "False"));
        list.add(new TorF("Community gardens waste space.", "False"));
        list.add(new TorF("Intergenerational friendship is impossible.", "False"));
        list.add(new TorF("Social problems have simple solutions.", "False"));
        
        // Questions about volunteering and civic engagement (TRUE statements)
        list.add(new TorF("Volunteering benefits the volunteer too.", "True"));
        list.add(new TorF("Community involvement is optional.", "False"));
        list.add(new TorF("Peaceful protests can create change.", "True"));
        list.add(new TorF("Democracy requires active participation.", "True"));
        
        // Questions about social issues and global awareness (TRUE statements)
        list.add(new TorF("Environmental protection affects everyone.", "True"));
        list.add(new TorF("Social problems affect everyone.", "True"));
        list.add(new TorF("Privilege comes with responsibility.", "True"));
        list.add(new TorF("Sustainable living is a choice.", "True"));
        list.add(new TorF("Global problems need local solutions.", "True"));
        list.add(new TorF("Economic inequality affects health.", "True"));
        list.add(new TorF("Climate change is a social issue.", "True"));
        
        // Questions about peer influence and mental health (mixed answers)
        list.add(new TorF("Peer pressure is always negative.", "False"));
        list.add(new TorF("Mental health is not important.", "False"));
        list.add(new TorF("Gratitude improves mental health.", "True"));
        list.add(new TorF("Leadership requires social awareness.", "True"));
        
        // Questions about relationships and communication (TRUE statements)
        list.add(new TorF("Language barriers prevent friendship.", "False"));
        list.add(new TorF("Conflict resolution requires compromise.", "True"));
        list.add(new TorF("Forgiveness benefits the forgiver.", "True"));
        
        // Return the complete list of True/False questions
        return list;
    }
}