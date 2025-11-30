package com.moneyfarm.sections.wizard.pages;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.fragments.AbsPagerFragment;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import io.sentry.protocol.Message;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: AbsPage.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u0006\u001a\u00020\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0004J\u0006\u0010\u0011\u001a\u00020\u0012JX\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0018\b\u0002\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a2\u0012\b\u0002\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001dJ\b\u0010\u001f\u001a\u00020\u0014H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/AbsPage;", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "<init>", "()V", "parent", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "getParent", "()Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "setParent", "(Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;)V", "Lcom/moneyfarm/fragments/AbsPagerFragment$IPagerFragmentParent;", "getTitle", "", "getKey", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "key", "getManager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "onLoadNext", "", AddPensionActivity.STEP_ID, "url", "paramsStrategy", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", Message.JsonKeys.PARAMS, "", "", "trackEvents", "", "Lcom/moneyfarm/data/legacy/WizardEvent;", "onShowMenu", "Page", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsPage extends AbsPagerFragment {
    public static final int $stable = 8;
    protected AbsPagerWrapperFragment parent;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public final AbsPagerWrapperFragment getParent() {
        AbsPagerWrapperFragment absPagerWrapperFragment = this.parent;
        if (absPagerWrapperFragment != null) {
            return absPagerWrapperFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parent");
        return null;
    }

    /* renamed from: setParent, reason: collision with other method in class */
    protected final void m21171setParent(AbsPagerWrapperFragment absPagerWrapperFragment) {
        Intrinsics.checkNotNullParameter(absPagerWrapperFragment, "<set-?>");
        this.parent = absPagerWrapperFragment;
    }

    public final AbsPagerFragment setParent(AbsPagerWrapperFragment parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        m21171setParent(parent);
        return this;
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public AbsPagerFragment.IPagerFragmentParent getParent() {
        return getParent();
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public String getTitle() {
        return getManager().getMFlowTitle();
    }

    protected final String getKey(WizardComponent component, String key) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(key, "key");
        return component.getId() + FileUtils.HIDDEN_PREFIX + key;
    }

    public final WizardManager getManager() {
        Object obj = getParent().getParams().get(WizardFlowActivity.PARAM_MANAGER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.moneyfarm.sections.wizard.WizardManager");
        return (WizardManager) obj;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AbsPage.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/AbsPage$Page;", "Lcom/moneyfarm/fragments/AbsPage;", "", "<init>", "(Ljava/lang/String;I)V", "StarterPageAddBankAccount", "StarterPageAddFunds", "StarterPageCreateSipp", "StarterPageDisinvestment", "StarterPageInitialFunding", "StarterPageJisaBeneficiaryUpdate", "StarterPagePersonalDetailsUpdate", "StarterPageOnBoarding", "StarterPagePip", "StarterPagePortfolioCreation", "StarterPageShareInvesting", "StarterPageTransferJISA", "StarterPageTransferSIPP", "StarterPagePensionMiniJourney", "StarterPageWithdrawal", "StarterPageIdentificationDocumentUpdate", "LowKnowledgeComponentPage", "MultiComponentPage", "PortfolioPreviewPage", "getFragment", "Lcom/moneyfarm/fragments/AbsPagerFragment;", "parent", "Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;", "noHistory", "", "clearStackAfterCompletion", "isFunctionNode", "skip", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Page implements com.moneyfarm.fragments.AbsPage {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Page[] $VALUES;
        public static final Page StarterPageAddBankAccount = new Page("StarterPageAddBankAccount", 0);
        public static final Page StarterPageAddFunds = new Page("StarterPageAddFunds", 1);
        public static final Page StarterPageCreateSipp = new Page("StarterPageCreateSipp", 2);
        public static final Page StarterPageDisinvestment = new Page("StarterPageDisinvestment", 3);
        public static final Page StarterPageInitialFunding = new Page("StarterPageInitialFunding", 4);
        public static final Page StarterPageJisaBeneficiaryUpdate = new Page("StarterPageJisaBeneficiaryUpdate", 5);
        public static final Page StarterPagePersonalDetailsUpdate = new Page("StarterPagePersonalDetailsUpdate", 6);
        public static final Page StarterPageOnBoarding = new Page("StarterPageOnBoarding", 7);
        public static final Page StarterPagePip = new Page("StarterPagePip", 8);
        public static final Page StarterPagePortfolioCreation = new Page("StarterPagePortfolioCreation", 9);
        public static final Page StarterPageShareInvesting = new Page("StarterPageShareInvesting", 10);
        public static final Page StarterPageTransferJISA = new Page("StarterPageTransferJISA", 11);
        public static final Page StarterPageTransferSIPP = new Page("StarterPageTransferSIPP", 12);
        public static final Page StarterPagePensionMiniJourney = new Page("StarterPagePensionMiniJourney", 13);
        public static final Page StarterPageWithdrawal = new Page("StarterPageWithdrawal", 14);
        public static final Page StarterPageIdentificationDocumentUpdate = new Page("StarterPageIdentificationDocumentUpdate", 15);
        public static final Page LowKnowledgeComponentPage = new Page("LowKnowledgeComponentPage", 16);
        public static final Page MultiComponentPage = new Page("MultiComponentPage", 17);
        public static final Page PortfolioPreviewPage = new Page("PortfolioPreviewPage", 18);

        /* compiled from: AbsPage.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Page.values().length];
                try {
                    iArr[Page.StarterPageAddBankAccount.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Page.StarterPageAddFunds.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Page.StarterPageDisinvestment.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Page.StarterPageInitialFunding.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Page.StarterPageJisaBeneficiaryUpdate.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Page.StarterPageOnBoarding.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Page.StarterPagePersonalDetailsUpdate.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Page.StarterPagePip.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Page.StarterPagePortfolioCreation.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Page.StarterPageShareInvesting.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Page.StarterPageTransferJISA.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Page.StarterPageTransferSIPP.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[Page.StarterPageCreateSipp.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[Page.StarterPagePensionMiniJourney.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[Page.StarterPageWithdrawal.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[Page.StarterPageIdentificationDocumentUpdate.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[Page.LowKnowledgeComponentPage.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[Page.MultiComponentPage.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[Page.PortfolioPreviewPage.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ Page[] $values() {
            return new Page[]{StarterPageAddBankAccount, StarterPageAddFunds, StarterPageCreateSipp, StarterPageDisinvestment, StarterPageInitialFunding, StarterPageJisaBeneficiaryUpdate, StarterPagePersonalDetailsUpdate, StarterPageOnBoarding, StarterPagePip, StarterPagePortfolioCreation, StarterPageShareInvesting, StarterPageTransferJISA, StarterPageTransferSIPP, StarterPagePensionMiniJourney, StarterPageWithdrawal, StarterPageIdentificationDocumentUpdate, LowKnowledgeComponentPage, MultiComponentPage, PortfolioPreviewPage};
        }

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean noHistory() {
            return false;
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean skip(AbsPagerWrapperFragment parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return false;
        }

        private Page(String str, int i) {
        }

        static {
            Page[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public AbsPagerFragment getFragment(AbsPagerWrapperFragment parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return new StarterPage(Wizard.Type.AddBankAccount).setParent(parent);
                case 2:
                    return new StarterPage(Wizard.Type.AddFunds).setParent(parent);
                case 3:
                    return new StarterPage(Wizard.Type.Disinvestment).setParent(parent);
                case 4:
                    return new StarterPage(Wizard.Type.InitialFunding).setParent(parent);
                case 5:
                    return new StarterPage(Wizard.Type.JisaBeneficiaryUpdate).setParent(parent);
                case 6:
                    return new StarterPage(Wizard.Type.OnBoarding).setParent(parent);
                case 7:
                    return new StarterPage(Wizard.Type.PersonalDetailsUpdate).setParent(parent);
                case 8:
                    return new StarterPage(Wizard.Type.PIP).setParent(parent);
                case 9:
                    return new StarterPage(Wizard.Type.PortfolioCreation).setParent(parent);
                case 10:
                    return new StarterPage(Wizard.Type.ShareInvesting).setParent(parent);
                case 11:
                    return new StarterPage(Wizard.Type.TransferJISA).setParent(parent);
                case 12:
                    return new StarterPage(Wizard.Type.TransferSipp).setParent(parent);
                case 13:
                    return new StarterPage(Wizard.Type.CreateSipp).setParent(parent);
                case 14:
                    return new StarterPage(Wizard.Type.PensionMiniJourney).setParent(parent);
                case 15:
                    return new StarterPage(Wizard.Type.Withdrawal).setParent(parent);
                case 16:
                    return new StarterPage(Wizard.Type.IdentificationDocumentUpdate).setParent(parent);
                case 17:
                    return new LowKnowledgeComponentPage().setParent(parent);
                case 18:
                    return new MultiComponentPage().setParent(parent);
                case 19:
                    return new PortfolioPreviewPage().setParent(parent);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean clearStackAfterCompletion() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                    return true;
                default:
                    return false;
            }
        }

        @Override // com.moneyfarm.fragments.AbsPage
        public boolean isFunctionNode() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                    return true;
                default:
                    return false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onLoadNext$default(AbsPage absPage, String str, String str2, Wizard.ParamsStrategy paramsStrategy, Map map, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadNext");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            paramsStrategy = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        absPage.onLoadNext(str, str2, paramsStrategy, map, list);
    }

    public final void onLoadNext(String stepId, String url, Wizard.ParamsStrategy paramsStrategy, Map<String, ? extends Object> params, List<WizardEvent> trackEvents) {
        Object obj = getParent().getParams().get(WizardFlowActivity.PARAM_ON_LOAD);
        Function5 function5 = TypeIntrinsics.isFunctionOfArity(obj, 5) ? (Function5) obj : null;
        if (function5 != null) {
            function5.invoke(stepId, url, paramsStrategy, params, trackEvents);
        }
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public void onShowMenu() {
        super.onShowMenu();
        getParent().customizeToolbar(getParent().getToolbar());
    }
}
