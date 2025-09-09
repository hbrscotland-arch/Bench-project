public class Cmsdemo {

    package com.example;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;
import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.io.File;
import org.apache.commons.io.FileUtils;

    public class UntitledTestCase {
        private WebDriver driver;
        private String baseUrl;
        private boolean acceptNextAlert = true;
        private StringBuffer verificationErrors = new StringBuffer();
        private JavascriptExecutor js;
        @BeforeClass(alwaysRun = true)
        public void setUp() throws Exception {
            System.setProperty("webdriver.chrome.driver", "");
            driver = new ChromeDriver();
            baseUrl = "https://www.google.com/";
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            js = (JavascriptExecutor) driver;
        }
        @Test
        public void testUntitledTestCase() throws Exception {
            driver.get("https://wp.qa.hbr.org/wp-admin/edit.php");
            driver.findElement(By.id("post-search-input")).click();
            driver.findElement(By.id("post-search-input")).clear();
            driver.findElement(By.id("post-search-input")).sendKeys("A Better Way to Deliver Bad News");
            driver.findElement(By.id("search-submit")).click();
            driver.findElement(By.linkText("Edit")).click();
            driver.get("https://wp.qa.hbr.org/wp-admin/post.php?post=57134&action=edit");
            driver.findElement(By.id("content")).click();
            driver.get("https://wp.qa.hbr.org/wp-admin/edit.php");
            driver.findElement(By.xpath("//div[@id='wpbody-content']/div[5]/a")).click();
            driver.get("https://wp.qa.hbr.org/wp-admin/post-new.php");
            driver.findElement(By.id("content")).clear();
            driver.findElement(By.id("content")).sendKeys("Mike Wilson\n[derivative id=57135]\n\nGiving feedback to your employees, particularly when their performances fall short of expectations, is one of the most critical roles you play as a manager. For most people, it&#8217;s also one of the most dreaded. Such conversations can be very unpleasant&#8212;emotions can run high, tempers can flare. And so, fearing that an employee will become defensive and that the conversation will only strain the relationship, the boss all too often inadvertently sabotages the meeting by preparing for it in a way that stifles honest discussion. This is an unintentional&#8212;indeed, unconscious&#8212;habit that&#8217;s a byproduct of stress and that makes it difficult to deliver corrective feedback effectively.\n\nThe good news is that these conversations don&#8217;t have to be so hard. By changing the mind-set with which you develop and deliver negative feedback, you can greatly increase the odds that the process will be a success&#8212;that you will have productive conversations, that you won&#8217;t damage relationships, and that your employees will make real improvements in performance. In the pages that follow, I&#8217;ll describe what goes wrong during these meetings and why. I&#8217;ll look in detail at how real-life conversations have unfolded and what the managers could have done differently to reach more satisfying outcomes. As a first step, let&#8217;s look at the way bosses prepare feedback&#8212;that is, the way they frame issues in their own minds in advance of a discussion.\nFraming Feedback\nIn an ideal world, a subordinate would accept corrective feedback with an open mind. He or she would ask a few clarifying questions, promise to work on the issues discussed, and show signs of improvement over time. But things don&#8217;t always turn out this way.\n\nLet&#8217;s consider the following example. Liam, a vice president at a consumer products company, had heard some complaints about a product manager, Jeremy. (Names and other identifying information for the subjects mentioned in this article have been altered.) Jeremy consistently delivered high-quality work on time, but several of his subordinates had grumbled about his apparent unwillingness to delegate. They felt their contributions weren&#8217;t valued and that they didn&#8217;t have an opportunity to learn and grow. What&#8217;s more, Liam worried that Jeremy&#8217;s own career prospects would be limited if his focus on the day-to-day details of his subordinates&#8217; work kept him from taking on more strategic projects. As his boss, Liam felt a responsibility to let Jeremy know about his concerns. Here&#8217;s how the conversation unfolded:\n\nLiam: &#8220;I&#8217;d like to discuss your work with you. You&#8217;re doing a great job, and we really value your contributions. But I think you do too much. You have some great people working for you; why not delegate a little more?&#8221;\n\nJeremy: &#8220;I don&#8217;t understand. I delegate when I think it&#8217;s appropriate. But a lot of people in this company rely on quality work coming out of my department, so I need to stay involved.&#8221;\n\nLiam: &#8220;Yes, and we all appreciate your attention to detail. But your job as a manager is to help your employees grow into new roles and take on more responsibility. Meanwhile, you&#8217;re so focused on the details that you don&#8217;t have time to think about the bigger picture, about the direction you&#8217;re taking this product.&#8221;\n\nJeremy: &#8220;That&#8217;s not true. I&#8217;m always thinking about the future.&#8221; \n\nLiam: &#8220;I&#8217;m just saying, you&#8217;d have more time for strategic thinking if you weren&#8217;t so mired in the day-to-day stuff.&#8221;\n\nJeremy: &#8220;Are you saying I&#8217;m not a strategic thinker?&#8221;\n\nLiam: &#8220;You&#8217;re so busy dotting every i and crossing every t that I just don&#8217;t know what kind of thinking you&#8217;re capable of!&#8221;\n\nThis type of exchange is surprisingly common. Each side pushes his point of view more and more aggressively, and the conversation escalates until a relatively minor difference becomes much more dramatic. (For a visual representation of a deteriorating discussion, see the exhibit &#8220;Scripted Escalation.&#8221;) Often, as Liam did in the preceding conversation, one person or the other unintentionally says something overly critical. Of course, it may not get to that point&#8212;one or both parties may choose to give in rather than fight. But either way, escalate or fold, the subordinate probably hasn&#8217;t accepted the news the boss set out to deliver. Managers tend to attribute such nonacceptance to employees&#8217; pride or defensiveness. Indeed, it&#8217;s not unusual for people to feel defensive about their work or, for that matter, to hold inflated views of their performance and capabilities. But more often than not, the boss is also to blame. Let&#8217;s examine why.\n\n[derivative id=57136]\n\nWhenever we face a decision or situation, we frame it, consciously or not. At its simplest, a frame is the decision maker&#8217;s image of a situation&#8212;that is, the way he or she pictures the circumstances and elements surrounding the decision. The frame defines the boundaries and dimensions of the decision or situation&#8212;for instance, which issues will be looked at, which components are in and which are out, how various bits of information will be weighed, how the problem might be solved or a successful outcome determined, and so on. Managers tend to frame difficult situations and decisions in a way that is narrow (alternatives aren&#8217;t included or even considered) and binary (there are only two possible outcomes&#8212;win or lose). Then, during the feedback discussion, their framing remains frozen&#8212;unchanged, regardless of the direction the conversation takes.\n\nIn anticipation of the conversation with Jeremy, for example, Liam framed the problem in his mind as &#8220;Jeremy&#8217;s too controlling.&#8221; This is a narrow framing because it excludes many alternative explanations&#8212;for instance, &#8220;Jeremy would really like to hand off some responsibility but doesn&#8217;t know how and is embarrassed to acknowledge that.&#8221; Or &#8220;Jeremy is actually delegating as much as he can given his subordinates&#8217; current skill levels; they are frustrated but really cannot handle more than they do.&#8221; Or maybe &#8220;Jeremy is delegating quite a lot, but Frank and Joan have some other ax to grind.&#8221; Liam may be making matters worse without realizing it by sending Jeremy mixed signals: &#8220;Empower your subordinates, but make no mistakes.&#8221; We don&#8217;t know for sure; nor does Liam.\n\nOperating from this narrow view, Liam also approached the discussion with a binary framing that leaves both parties with very little room to maneuver: &#8220;Jeremy must learn to delegate or we&#8217;ll lose Frank and Joan&#8212;and meanwhile, he&#8217;ll burn himself out.&#8221; Last but not least, Liam&#8217;s framing remained frozen throughout the exchange despite clear signals that Jeremy was not buying the feedback. At no point was Liam processing, let alone addressing, Jeremy&#8217;s objections. It&#8217;s no surprise that the meeting ended badly.\nThe Dangers of Easing in\nAfter they&#8217;ve had a few bad experiences delivering narrowly framed feedback, managers tend to fall back on the conventional wisdom that it&#8217;s better to soften bad news with some good. \n\nThey try to avoid uncomfortable confrontations by using an indirect approach: They make up their minds about an issue and then try to help their employees reach the same conclusions by asking a carefully designed set of questions.\n\nAt first glance, this type of &#8220;easing in&#8221; seems more open and fair than the forthright approach that Liam took, since the manager is involving the subordinate in a conversation, however scripted. But like the forthright approach, easing in reflects a narrow and binary framing that typically remains frozen throughout the process. Indeed, there would be no need to ease in if the manager were approaching the conversation with a truly open mind. And easing in carries an additional risk: The employee may not give you the answers you&#8217;re looking for.\n\nFor example, Alex, an executive at a pharmaceuticals company, had some difficult news to communicate to one of his subordinates, Erin. She was a middle manager at the company and did an excellent job handling her department but was not contributing satisfactorily to a companywide task force chaired by Alex. Erin was remarkably silent during the meetings, which led Alex to conclude that she was too busy to participate fully and had little to offer the group. Alex&#8217;s solution? Take her off the task force so she could focus on her primary responsibilities. But because he suspected Erin would be hurt or insulted if he suggested she step down, Alex hoped to prompt her to resign from the committee by asking her a series of questions that would make her see she was too busy to continue. Let&#8217;s look at what happened.\n\nAlex: &#8220;Do you sometimes feel as though you&#8217;re wasting your time in the task force meetings?&#8221;\n\nErin: &#8220;No, I learn a lot from the meetings&#8212;and from watching the way you run them.&#8221;\n\nAlex: &#8220;But do you find that your mind is on your daily job when you&#8217;re at committee meetings?&#8221;\n\nErin: &#8220;Not really. I hope I haven&#8217;t given you the impression that I&#8217;m not fully committed. I think this is important work, and I&#8217;m excited to be a part of it, and I think I have some good ideas to offer.&#8221;\n\nAlex: &#8220;What if you could participate more informally? You could take yourself off the team as a permanent member, but you could continue to receive the agenda and minutes and contribute when your particular area of expertise is required.&#8221; \n\nErin: &#8220;It sounds like you want me off the committee. Why? I don&#8217;t think the committee work has undermined my commitment to my real work. I&#8217;m making my numbers. Plus, it&#8217;s a learning opportunity.&#8221;\n\nAlex: &#8220;No, no, I just want to make sure it&#8217;s something you really want to do.&#8221;\n\nErin: &#8220;It is.&#8221;\n\nAs you can see, Erin didn&#8217;t play along. Alex was not ready for a confrontation, so he folded&#8212;and lost. He didn&#8217;t get Erin off the committee, nor did he communicate his view that her committee work was subpar, so he has no way to help her improve her performance. What&#8217;s more, he introduced a source of stress into their relationship: Erin is likely to have been unsettled by the interaction, as Alex implied some level of dissatisfaction with her performance without telling her what it is.\n\nAs in our previous example, Alex&#8217;s framing of the issue was narrow: &#8220;Erin doesn&#8217;t talk at the meetings, probably because she&#8217;s overloaded, so the committee is a waste of her time.&#8221; His framing was also binary; the interaction could be a success only if Erin agreed to get off the committee without losing her motivation for her regular work. And this framing remained frozen because Alex was concentrating on asking the &#8220;right&#8221; questions and couldn&#8217;t process anything but the &#8220;right&#8221; answers.\n\nMeanwhile, Erin may actually benefit from being on the committee, even if she doesn&#8217;t say much. She learns a lot, and it gives her visibility. And if she can find a way to contribute more, the committee may well benefit from her membership. But by framing the issue the way he did, Alex excluded other possible solutions, any of which may have been more productive for all concerned: Maybe Erin would talk more in t he meetings if Alex probed the reasons for her silence and helped her find a way to contribute what may be very valuable insights. And if overwork is indeed an issue, perhaps there are duties Erin might give up to gain more time and energy.\n\nEasing in is a gamble. You might get lucky, but you have only half the cards. The subordinate may not give you the answers you&#8217;re looking for, as we saw with Erin, either because she genuinely doesn&#8217;t agree or because she sees that the game is rigged and refuses to play along. Or the subordinate may decide to stop resisting and pretend to go along but still fail to believe the feedback. And there&#8217;s another risk, regardless of how the conversation ends: The employee may forever lose confidence in his or her boss. Erin may always wonder what Alex has up his sleeve, having caught him being disingenuous once.\n\nIndeed, that&#8217;s what happened to Mark, a marketing director at a large consulting firm. His boss, Rene, had called him into a meeting to discuss his role, and Mark left the meeting having relinquished control of his pet project, developing and implementing the company&#8217;s first advertising campaign. Rene had asked him a series of seemingly innocuous questions, such as &#8220;Do you find endless meetings with different agencies to be a waste of your time?&#8221; and &#8220;Do you feel like your time would be better spent developing new communications materials?&#8221; Mark eventually accepted what was clearly the &#8220;right&#8221; conclusion from his boss&#8217;s perspective&#8212;to surrender the project&#8212;even though he wanted to continue. Worse, he didn&#8217;t know why Rene wanted him off the project, so as a learning opportunity, it was wasted. His relationship with his boss is now tainted; Mark can no longer take Rene&#8217;s comments at face value. \nWhy Is It So Hard?\nIt&#8217;s very clear from a distance what went wrong for Liam and Alex. Most managers today are well trained and well meaning; why can&#8217;t they see what they&#8217;re doing wrong? The tendency to frame threatening situations in narrow terms can be traced to the combination of several phenomena.\n\nFirst, research shows that when analyzing others&#8217; behavior, most people tend to overestimate the effect of a person&#8217;s stable characteristics&#8212;the individual&#8217;s disposition and capabilities&#8212;and underestimate the impact of the specific conditions under which that person is operating. So, for instance, a manager will attribute a subordinate&#8217;s performance problems to his or her disposition rather than to circumstances in the workplace, leading to a rather simplistic interpretation. This phenomenon is known as the fundamental attribution error.\n\n[derivative id=143280]\n\nSecond, people are more prone to committing the fundamental attribution error when they operate under demanding conditions. We can better distinguish the impact of situational forces when we have time and energy to spare than when we face multiple demands on our attention. Unfortunately, managers tend to be busy. Facing huge workloads and tight deadlines, they have limited time and attention to engage in exhaustive analyses of all the potential causes of the situations they observe or of the many possible solutions to a given problem. So they settle on the first acceptable explanation. &#8220;Jeremy&#8217;s too controlling&#8221; explained all the symptoms, so Liam did not go further.\n\nResearch can also give us some insight into why bosses tend to frame things in a binary way. In particular, Harvard Business School professor Chris Argyris&#8217;s work over nearly five decades has established that under stressful circumstances, people behave in predictable ways. They design their behaviors, often unconsciously, to gain control of a situation and to win&#8212;which means, unfortunately, that the other side usually has to lose. That&#8217;s binary framing.\n\nAnd why is it so hard for bosses to revise their restrictive framing midstream? For several powerful reasons. First, bosses don&#8217;t set out to frame situations in restrictive ways; they do so unconsciously, most of the time, and it&#8217;s hard to question a constraint that we don&#8217;t know we&#8217;re imposing on ourselves. Second, humans tend to assume that other reasonable people will see the situation as they see it. That&#8217;s called the false consensus effect. Our framing of an issue represents our view of reality, the facts as we see them. We are reasonable and competent people; why would others see the situation differently?\n\nBosses can get past these hurdles by recognizing them and becoming more conscious and careful when framing decisions. But then they have to beat another cause of frozen framing: a busy processor. For instance, Liam becomes increasingly stressed as Jeremy continues to push back against his version of the facts, and both devote so much energy to trying to control their growing irritation that they have few resources left to listen, process, and respond constructively.\nReframing Feedback\nLet&#8217;s be clear: I&#8217;m not suggesting that bosses systematically misdiagnose the causes of their subordinates&#8217; performance problems. Liam&#8217;s and Alex&#8217;s early diagnoses may well have been right. And even if their feedback discussions had been more productive, their subordinates may not have been able to sufficiently improve their performances to meet their bosses&#8217; expectations. But Jeremy and Erin will almost certainly fail to improve if they don&#8217;t understand and accept the feedback. Restrictive framing not only makes feedback conversations more stressful than they need to be, it also increases the likelihood that subordinates won&#8217;t believe what their bosses say. Indeed, subordinates are more likely to accept and act on their bosses&#8217; feedback if they feel it is developed and communicated fairly. (See the sidebar &#8220;Making Feedback More Acceptable.&#8221;)\n\n[derivative id=57137]\n\nSo, for instance, imagine how differently Liam and Jeremy&#8217;s conversation might have gone had the manager framed his concerns more broadly: &#8220;I&#8217;ve heard complaints that Jeremy isn&#8217;t delegating&#8212;and some of his employees are feeling sufficiently frustrated that I&#8217;m afraid we&#8217;ll start losing them. I&#8217;d like to find out if Jeremy knows about the complaints and get his take on the situation.&#8221; \n\nThis frame isn&#8217;t narrow. Liam hasn&#8217;t reached a conclusion about why Jeremy doesn&#8217;t delegate or whether, indeed, Jeremy is refusing to delegate at all. Nor is the frame binary. Liam hasn&#8217;t fixed on a win-or-lose outcome. And because Liam hasn&#8217;t entered the conversation with a preconceived outcome in mind, he has nothing on which to freeze. Now, Liam can open the conversation in a much more open way. He might say, for instance, &#8220;Jeremy, I don&#8217;t know if you&#8217;re aware of this&#8212;or if it&#8217;s true or not&#8212;but I&#8217;ve heard that Frank and Joan are anxious to take on a bit more responsibility. What do you think?&#8221; This can lead to a discussion of Frank&#8217;s and Joan&#8217;s capabilities, as well as Jeremy&#8217;s own role and aspirations, without locking Jeremy and Liam into a test of wills.\n\nAs for Alex, instead of approaching the meeting with the goal of getting Erin off the committee with minimal damage, he could have framed the interaction more broadly: &#8220;I have a great subordinate who doesn&#8217;t say much on the committee. Let&#8217;s sit down and talk about her work, the committee, her career plans, and how committee membership fits in with those plans.&#8221; Because this framing doesn&#8217;t fix on a win-or-lose outcome, Alex would have felt less need to control the discussion and hence less compelled to ease in.&#8226; &#8226; &#8226; \n\nWhile most managers can easily see what they&#8217;re doing wrong when shown how they&#8217;ve developed and presented their feedback, restrictive framing remains a surprisingly persistent problem, even for seasoned managers who excel at other aspects of leadership. But giving feedback doesn&#8217;t have to be stressful for you, demoralizing for your employees, or damaging to your professional relationships.\n\nOffering more effective critiques requires that you learn to recognize the biases that color the development of feedback. It requires that you take the time to consider alternative explanations for behaviors you&#8217;ve witnessed rather than leaping to hasty conclusions that only serve to paint you and your subordinates into a corner. And it requires that you take into account the circumstances an employee is working under rather than attributing weak performance to the person&#8217;s disposition.\n\nIn short, it requires a broad and flexible approach, one that will convince your employees that the process is fair and that you&#8217;re ready for an honest conversation.");
            driver.findElement(By.id("title")).click();
            driver.findElement(By.id("title")).clear();
            driver.findElement(By.id("title")).sendKeys("Test Post for wordpress regression tests");
            driver.get("https://wp.qa.hbr.org/wp-admin/post.php?post=57134&action=edit");
            driver.findElement(By.xpath("//div[@id='coauthors-list']/div/span")).click();
            driver.findElement(By.name("coauthors-main")).click();
            driver.findElement(By.xpath("//div[@id='coauthorsdiv']/div")).click();
            driver.findElement(By.id("poststuff")).click();
            driver.findElement(By.id("post")).submit();
            driver.findElement(By.name("coauthorsinput[]")).clear();
            driver.findElement(By.name("coauthorsinput[]")).sendKeys("Jean-Francois Manzoni and Jean-Louis Barsoux");
            driver.findElement(By.name("coauthorsinput[]")).click();
            driver.findElement(By.name("coauthorsinput[]")).click();
            driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Done'])[1]/following::li[1]")).click();
            driver.findElement(By.xpath("//div[@id='submitdiv']/h2")).click();
            driver.findElement(By.xpath("//div[@id='submitdiv']/button/span[2]")).click();
            driver.findElement(By.id("save-post")).click();
            driver.get("https://wp.qa.hbr.org/wp-admin/post.php?post=336063&action=edit&message=1");
            acceptNextAlert = true;
            driver.get("https://wp.qa.hbr.org/wp-admin/post.php?post=336063&action=edit");
            driver.findElement(By.id("publish-clone")).click();
            assertTrue(closeAlertAndGetItsText().matches("^Are you sure you want to publish this[\\s\\S]$"));
            driver.findElement(By.id("post-preview")).click();
            driver.get("https://wp.qa.hbr.org/?p=336063&preview=true&preview_id=336063&_thumbnail_id=-1");
            //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_1 | ]]
            driver.get("https://preview.qa.hbr.org/2022/08/test-post-for-wordpress-regression-tests");
            driver.close();
            driver.get("https://jenkins-hbrg-new.hbsp.harvard.edu/");
            driver.get("https://git.harvardbusiness.org/orgs/HBRG/repositories?page=2");
            driver.findElement(By.xpath("//main[@id='js-pjax-container']/div/header/div/h1/a")).click();
            driver.get("https://git.harvardbusiness.org/HBRG");
            driver.findElement(By.linkText("hbr.org-content-QA")).click();
            driver.findElement(By.linkText("website")).click();
            driver.findElement(By.linkText("article-content")).click();
            driver.findElement(By.linkText("2022")).click();
            driver.findElement(By.linkText("08")).click();
            driver.findElement(By.linkText("test-post-for-wordpress-regression-tests.xml")).click();
            driver.findElement(By.xpath("//div[@id='wpbody-content']/div[5]/a")).click();
            driver.get("https://wp.qa.hbr.org/wp-admin/post-new.php");
            driver.findElement(By.id("title")).clear();
            driver.findElement(By.id("title")).sendKeys("CMS end to end test flow");
            driver.findElement(By.id("content")).click();
            driver.findElement(By.id("content")).clear();
            driver.findElement(By.id("content")).sendKeys("It was only after my client said, &#8220;You never offer your opinions, and it makes me think you&#8217;re not interested in our projects,&#8221; that I discovered my agreeability had a consequence. It hit me like a ton of bricks. From then on, I began to <a href=\"https://www1.qa.hbr.org/2021/06/christine-vs-work-how-to-give-feedback-especially-when-youre-dreading-it\">offer feedback</a>. Together, we built plans and discussed their pros and cons before execution. I asked questions &#8212; about our projects, processes, and how each impacted the company goals. Our working relationship strengthened, as did our ability to deliver great results.\n\nA few years later, I realized the powerful impact that experience had on me. During a meeting, my new boss said, &#8220;Why do you question every small process?&#8221; I&#8217;d become what you might call a skeptic &#8212; but in a good way. We often equate skepticism with doubts or reservations, but healthy skepticism just means we&#8217;re challenging conventional wisdom, looking for new evidence, or trying a different perspective.\n\nTo make informed and thoughtful decisions, I began placing weight on evidence over authority. When I was asked to write an article, my first response was, &#8220;I&#8217;m all for it, but what suggests our readers want this?&#8221; When I was asked to review a book cover, I&#8217;d say, &#8220;The colors look great, but how do we know the design will resonate with our audience?&#8221; My work became more meaningful because it had real intention behind it. Skepticism is a practice that serves me well, even today. You can learn to use it, too. The secret? Present your skepticism from a place of curiosity &#8212; not judgement &#8212; with the intention of serving the greater good, as opposed to playing devil&#8217;s advocate.");
            driver.findElement(By.id("insert-media-button")).click();
            driver.findElement(By.xpath("//ul[@id='__attachments-view-111']/li/div/div")).click();
            driver.findElement(By.xpath("//div[@id='__wp-uploader-id-0']/div[4]/div/div[2]/button")).click();
            driver.findElement(By.id("configuration-option-18172")).click();
            driver.findElement(By.name("coauthorsinput[]")).click();
            driver.findElement(By.name("coauthorsinput[]")).clear();
            driver.findElement(By.name("coauthorsinput[]")).sendKeys("bill");
            driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='bill'])[1]/following::li[1]")).click();
            driver.findElement(By.id("save-post")).click();
            driver.get("https://wp.qa.hbr.org/wp-admin/post.php?post=337825&action=edit&message=1");
            acceptNextAlert = true;
            driver.get("https://wp.qa.hbr.org/wp-admin/post.php?post=337825&action=edit");
            driver.findElement(By.id("publish-clone")).click();
            assertTrue(closeAlertAndGetItsText().matches("^Are you sure you want to publish this[\\s\\S]$"));
            driver.findElement(By.id("post-preview")).click();
            driver.get("https://wp.qa.hbr.org/?p=337825&preview=true&preview_id=337825&_thumbnail_id=-1");
            driver.get("https://preview.qa.hbr.org/2022/09/cms-end-to-end-test-flow");
            driver.get("https://git.harvardbusiness.org/HBRG/Playwright-Demo-Application/blob/master/src/test/java/com/example/demo/PlaywrightTestApplicationTests.java");
            driver.findElement(By.linkText("HBRG")).click();
            driver.get("https://git.harvardbusiness.org/HBRG");
            driver.findElement(By.linkText("hbr.org-content-QA")).click();
            driver.findElement(By.linkText("website")).click();
            driver.findElement(By.linkText("article-content")).click();
            driver.findElement(By.linkText("2022")).click();
            driver.findElement(By.linkText("09")).click();
            driver.findElement(By.xpath("//div[@id='repo-content-pjax-container']/div/div[3]/div[3]/div/div[3]/div[3]/span/a")).click();
        }

        @AfterClass(alwaysRun = true)
        public void tearDown() throws Exception {
            driver.quit();
            String verificationErrorString = verificationErrors.toString();
            if (!"".equals(verificationErrorString)) {
                fail(verificationErrorString);
            }
        }

        private boolean isElementPresent(By by) {
            try {
                driver.findElement(by);
                return true;
            } catch (NoSuchElementException e) {
                return false;
            }
        }

        private boolean isAlertPresent() {
            try {
                driver.switchTo().alert();
                return true;
            } catch (NoAlertPresentException e) {
                return false;
            }
        }

        private String closeAlertAndGetItsText() {
            try {
                Alert alert = driver.switchTo().alert();
                String alertText = alert.getText();
                if (acceptNextAlert) {
                    alert.accept();
                } else {
                    alert.dismiss();
                }
                return alertText;
            } finally {
                acceptNextAlert = true;
            }
        }
    }

}
