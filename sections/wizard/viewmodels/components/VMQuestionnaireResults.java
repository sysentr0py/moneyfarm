package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VMQuestionnaireResults.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0006\u0010\u0014\u001a\u00020\u0013¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMQuestionnaireResults;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "getAnswer", "question", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMQuestionnaireResults$Question;", "answerToInt", "", "answersResult", "Companion", "Question", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMQuestionnaireResults extends VMComponent {
    public static final int $stable = 8;
    private static final Map<String, Integer> contributionYears = MapsKt.mapOf(TuplesKt.to("twoYears", 1), TuplesKt.to("fiveYears", 2), TuplesKt.to("sevenYears", 3), TuplesKt.to("tenYears", 4), TuplesKt.to("twentyYears", 5), TuplesKt.to("overTwentyYears", 6));
    private static final Map<String, Integer> personalSavings = MapsKt.mapOf(TuplesKt.to("unknown", 1), TuplesKt.to("upTo3000", 1), TuplesKt.to("over3000UpTo5000", 2), TuplesKt.to("over5000", 3));
    private static final Map<String, Integer> riskTolerance = MapsKt.mapOf(TuplesKt.to(Constants.LOW, 1), TuplesKt.to("moderate", 2), TuplesKt.to(Constants.HIGH, 3));

    /* compiled from: VMQuestionnaireResults.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Question.values().length];
            try {
                iArr[Question.ContributionYears.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Question.PersonalSavings.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Question.RiskTolerance.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0() {
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMQuestionnaireResults$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMQuestionnaireResults.initValidator$lambda$0();
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMQuestionnaireResults(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMQuestionnaireResults.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMQuestionnaireResults$Question;", "", "<init>", "(Ljava/lang/String;I)V", "ContributionYears", "PersonalSavings", "RiskTolerance", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Question {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Question[] $VALUES;
        public static final Question ContributionYears = new Question("ContributionYears", 0);
        public static final Question PersonalSavings = new Question("PersonalSavings", 1);
        public static final Question RiskTolerance = new Question("RiskTolerance", 2);

        private static final /* synthetic */ Question[] $values() {
            return new Question[]{ContributionYears, PersonalSavings, RiskTolerance};
        }

        public static EnumEntries<Question> getEntries() {
            return $ENTRIES;
        }

        public static Question valueOf(String str) {
            return (Question) Enum.valueOf(Question.class, str);
        }

        public static Question[] values() {
            return (Question[]) $VALUES.clone();
        }

        private Question(String str, int i) {
        }

        static {
            Question[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getAnswer(Question question) {
        String str;
        Intrinsics.checkNotNullParameter(question, "question");
        Object param = getParam("questions");
        Map map = param instanceof Map ? (Map) param : null;
        if (map != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[question.ordinal()];
            if (i == 1) {
                Object obj = map.get("contributionYears");
                if (obj instanceof String) {
                    str = (String) obj;
                }
            } else if (i == 2) {
                Object obj2 = map.get("personalSavings");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                }
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Object obj3 = map.get("riskTolerance");
                if (obj3 instanceof String) {
                    str = (String) obj3;
                }
            }
            if (str != null) {
                Object value = getManager().getValue(str);
                if (value instanceof String) {
                    return (String) value;
                }
            }
            return null;
        }
        str = null;
        if (str != null) {
        }
        return null;
    }

    public final int answerToInt(Question question) {
        Intrinsics.checkNotNullParameter(question, "question");
        String answer = getAnswer(question);
        if (answer != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[question.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Integer num = personalSavings.get(answer);
                    if (num != null) {
                        return num.intValue();
                    }
                    return 0;
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Integer num2 = riskTolerance.get(answer);
                if (num2 != null) {
                    return num2.intValue();
                }
                return 0;
            }
            Integer num3 = contributionYears.get(answer);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        return 0;
    }

    public final int answersResult() {
        int i = 0;
        for (Question question : Question.values()) {
            i += answerToInt(question);
        }
        return i;
    }
}
