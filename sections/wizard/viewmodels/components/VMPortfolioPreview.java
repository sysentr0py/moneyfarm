package com.moneyfarm.sections.wizard.viewmodels.components;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.Beneficiary;
import com.moneyfarm.data.legacy.IbbotsonInfo;
import com.moneyfarm.data.legacy.PerformanceHistory;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.data.legacy.WizardNotification;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.p002enum.PortfolioManagementType;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.stories.AdvantagesMFM;
import com.moneyfarm.domain.stories.ProductAdvantagesMFM;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.thematics.models.UITheme;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import io.sentry.protocol.Request;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: VMPortfolioPreview.kt */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u009a\u00012\u00020\u0001:\n\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0003J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u0004J\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\n\u0010 \u001a\u0004\u0018\u00010!H&J\u0012\u0010X\u001a\u00020\u00172\b\u0010Y\u001a\u0004\u0018\u00010!H\u0016J\n\u0010Z\u001a\u0004\u0018\u00010!H\u0007J\b\u0010[\u001a\u00020\u0017H\u0016J\u0006\u0010\\\u001a\u00020]J\u0006\u0010^\u001a\u00020]J\u000e\u0010_\u001a\u00020\u00172\u0006\u0010`\u001a\u00020\u0003J\u0006\u0010a\u001a\u00020\u0017J\b\u0010b\u001a\u0004\u0018\u00010cJ\u0006\u0010d\u001a\u00020eJ\u0006\u0010f\u001a\u00020]J\u0006\u0010g\u001a\u00020]J\u0006\u0010h\u001a\u00020]J\u0006\u0010i\u001a\u00020]J\u0006\u0010j\u001a\u00020]J\u0006\u0010k\u001a\u00020\u0013J\n\u0010l\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010m\u001a\u00020nJ\b\u0010o\u001a\u0004\u0018\u00010\u0003J\b\u0010p\u001a\u0004\u0018\u00010\u0003J\u0012\u0010q\u001a\u00020e2\b\u0010r\u001a\u0004\u0018\u00010sH\u0002J\u0014\u0010t\u001a\b\u0012\u0004\u0012\u00020s0.2\u0006\u0010u\u001a\u00020vJ\u0006\u0010w\u001a\u00020\u0013J\u0010\u0010x\u001a\u00020v2\u0006\u0010u\u001a\u00020vH\u0004J(\u0010y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020{0z0.2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020s0.H\u0002J/\u0010}\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020{0z2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020s0\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\u0013¢\u0006\u0003\u0010\u0081\u0001J$\u0010\u0082\u0001\u001a\u00020{2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020s0\u007f2\u0007\u0010\u0083\u0001\u001a\u00020s¢\u0006\u0003\u0010\u0084\u0001J\u0010\u0010\u0085\u0001\u001a\u00020e2\u0007\u0010\u0086\u0001\u001a\u00020eJ+\u0010\u0087\u0001\u001a\u00020\u00172\u0007\u0010\u0088\u0001\u001a\u00020e2\u0007\u0010\u0089\u0001\u001a\u00020e2\u0007\u0010\u008a\u0001\u001a\u00020{2\u0007\u0010\u008b\u0001\u001a\u00020{J\u0007\u0010\u008c\u0001\u001a\u00020\u0013J\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001J\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001¢\u0006\u0005\b\u0093\u0001\u0010$J\u0007\u0010\u0094\u0001\u001a\u00020\u0003J\u0007\u0010\u0095\u0001\u001a\u00020eJ\u0010\u0010\u0096\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010.J\u001c\u0010\u0098\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0097\u00010.\u0018\u00010zJ\u0007\u0010\u0099\u0001\u001a\u00020\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\"\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0011\u0010'\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010$R\u0011\u0010)\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0011\u0010+\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b,\u0010$R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0011\u00104\u001a\u000205¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u00108\u001a\u000205¢\u0006\b\n\u0000\u001a\u0004\b9\u00107R\u0011\u0010:\u001a\u000205¢\u0006\b\n\u0000\u001a\u0004\b;\u00107R\u001c\u0010<\u001a\u00020=8\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010B\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR\u001c\u0010J\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010D\"\u0004\bL\u0010FR\u0010\u0010M\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0P0OX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u001d\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0P0U8F¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006\u009f\u0001"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "scaleIbbotsonEntries", "", "getScaleIbbotsonEntries", "()Z", "setup", "", "reset", "getPortfolioType", "Lcom/moneyfarm/data/enum/PortfolioType;", "setProductId", VMPortfolioPreview.WIZARD_PARAM_PRODUCT_ID_KEY, "getProductId", "getProduct", "Lcom/moneyfarm/data/publicApi/Product;", "getPreselectedState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "expectedReturnsV0Title", "getExpectedReturnsV0Title", "()Ljava/lang/String;", "expectedReturnsV0Subtitle", "getExpectedReturnsV0Subtitle", "expectedReturnsV0Performance", "getExpectedReturnsV0Performance", "expectedReturnsV0DescriptionCollapsed", "getExpectedReturnsV0DescriptionCollapsed", "expectedReturnsV0DescriptionExpanded", "getExpectedReturnsV0DescriptionExpanded", "wizardNotifications", "", "Lcom/moneyfarm/data/legacy/WizardNotification;", "getWizardNotifications", "()Ljava/util/List;", "setWizardNotifications", "(Ljava/util/List;)V", "ibbotsonDataLow", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$IbbotsonEntries;", "getIbbotsonDataLow", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$IbbotsonEntries;", "ibbotsonDataMedium", "getIbbotsonDataMedium", "ibbotsonDataHigh", "getIbbotsonDataHigh", "mStepLoadingTime", "", "getMStepLoadingTime$annotations", "()V", "getMStepLoadingTime", "()J", "portfolioPreviewStateRiskLow", "getPortfolioPreviewStateRiskLow", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "setPortfolioPreviewStateRiskLow", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;)V", "portfolioPreviewStateRiskMedium", "getPortfolioPreviewStateRiskMedium", "setPortfolioPreviewStateRiskMedium", "portfolioPreviewStateRiskHigh", "getPortfolioPreviewStateRiskHigh", "setPortfolioPreviewStateRiskHigh", "selectedPortfolioPreviewState", "mLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData;", "getMLiveData", "()Landroidx/lifecycle/MutableLiveData;", "liveData", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "selectState", "portfolioPreviewState", "selectedState", "onClearStorage", "getInitialAmount", "Ljava/math/BigDecimal;", "getMonthlyContribution", "setManagement", VMPortfolioPreview.WIZARD_PARAM_MANAGEMENT_STRATEGY_KEY, "setDefaultManagement", "getPortfolioBeneficiary", "Lcom/moneyfarm/data/legacy/Beneficiary;", "getTimeHorizon", "", "getOneTimePersonal", "getMonthlyPersonal", "getOneTimeEmployer", "getMonthlyEmployer", "getOneTimeTransfer", "getPortfolioIsDraft", "getRawManagement", "getManagement", "Lcom/moneyfarm/data/enum/PortfolioManagementType;", "getTimeHorizonStep", "getAmountStep", "getYear", "item", "Lcom/moneyfarm/data/legacy/PerformanceHistory;", "getValidatedPerformanceHistory", "risk", "Lcom/moneyfarm/data/enum/PortfolioRisk;", "isSuitabilityUpRisk", "getCompatibleRiskLevel", "getPerformanceData", "Lkotlin/Pair;", "", "items", "getPerformance", "performanceHistory", "", "bestPerformance", "([Lcom/moneyfarm/data/legacy/PerformanceHistory;Z)Lkotlin/Pair;", "getAnnualisedPerformance", "selectedItem", "([Lcom/moneyfarm/data/legacy/PerformanceHistory;Lcom/moneyfarm/data/legacy/PerformanceHistory;)D", "maxIbbotsonYears", "maxYears", "setupEntries", "startYear", "yearsShown", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "contribution", "areEntriesEmpty", "getInvestmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "getInvestmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getInvestmentAllocationDescriptionKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInvestmentAllocationDescriptionKey-2ABpdfo", "getPortfolioPreviewTitle", "getStoryAdvantagesMFMTrustPilotIndex", "getStoryAdvantagesMFM", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "getStoryAdvantagesByProductType", "trackSupportEvent", "Companion", "SustainabilityUiState", "PortfolioPreviewState", "IbbotsonEntries", "ResultData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class VMPortfolioPreview extends VMComponent {
    private static final long MILLISECONDS_IN_A_YEAR = 31536000000L;
    private static final String WIZARD_PARAM_AMOUNT_STEP_KEY = "amountStep";
    private static final String WIZARD_PARAM_BENEFICIARY_KEY = "beneficiary";
    private static final String WIZARD_PARAM_INVESTMENT_ALLOCATION_KEY = "investmentAllocation";
    private static final String WIZARD_PARAM_INVESTMENT_STYLE_KEY = "investmentStyle";
    private static final String WIZARD_PARAM_MANAGEMENT_STRATEGY_KEY = "management";
    private static final String WIZARD_PARAM_MONTHLY_EMPLOYER_KEY = "monthlyEmployer";
    private static final String WIZARD_PARAM_MONTHLY_PERSONAL_KEY = "monthlyPersonal";
    private static final String WIZARD_PARAM_ONE_TIME_EMPLOYER_KEY = "oneTimeEmployer";
    private static final String WIZARD_PARAM_ONE_TIME_PERSONAL_KEY = "oneTimePersonal";
    private static final String WIZARD_PARAM_ONE_TIME_TRANSFER_KEY = "oneTimeTransfer";
    private static final String WIZARD_PARAM_PORTFOLIO_IS_DRAFT_KEY = "isDraft";
    private static final String WIZARD_PARAM_PRODUCT_ID_KEY = "productId";
    private static final String WIZARD_PARAM_TIME_HORIZON_KEY = "timeHorizon";
    private static final String WIZARD_PARAM_TIME_HORIZON_STEP_KEY = "timeHorizonStep";
    private final Datamanager datamanager;
    private final IbbotsonEntries ibbotsonDataHigh;
    private final IbbotsonEntries ibbotsonDataLow;
    private final IbbotsonEntries ibbotsonDataMedium;
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final MutableLiveData<LiveDataResult<ResultData>> mLiveData;
    private final long mStepLoadingTime;
    private PortfolioPreviewState portfolioPreviewStateRiskHigh;
    private PortfolioPreviewState portfolioPreviewStateRiskLow;
    private PortfolioPreviewState portfolioPreviewStateRiskMedium;
    private PortfolioPreviewState selectedPortfolioPreviewState;
    private List<WizardNotification> wizardNotifications;
    public static final int $stable = 8;

    /* compiled from: VMPortfolioPreview.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[Product.values().length];
            try {
                iArr[Product.GiaAdvisory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Product.GiaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Product.IsaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Product.JisaDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Product.PipDiscretionary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Product.LifeInsuranceDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Product.SIPPDiscretionaryV2.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Product.SIPPDiscretionaryV2FAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Product.SIPPDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Product.GiaExecutionOnly.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Product.IsaExecutionOnly.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Product.IsaCash.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Product.GiaAdviceAndExecution.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioType.values().length];
            try {
                iArr2[PortfolioType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PortfolioType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PortfolioType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[PortfolioType.PIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[PortfolioType.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PortfolioRisk.values().length];
            try {
                iArr3[PortfolioRisk.Low.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[PortfolioRisk.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[PortfolioRisk.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[InvestmentAllocationEntity.values().length];
            try {
                iArr4[InvestmentAllocationEntity.Fixed.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[InvestmentAllocationEntity.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[InvestmentAllocationEntity.ManagedComponents.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr4[InvestmentAllocationEntity.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[PortfolioManagementType.values().length];
            try {
                iArr5[PortfolioManagementType.ADVISORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[PortfolioManagementType.DISCRETIONARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr5[PortfolioManagementType.XO.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    public static /* synthetic */ void getMStepLoadingTime$annotations() {
    }

    public abstract PortfolioType getPortfolioType();

    public abstract PortfolioPreviewState getPreselectedState();

    public abstract boolean getScaleIbbotsonEntries();

    public abstract void setup();

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioPreview(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, Datamanager datamanager, InvestmentAllocationMapper investmentAllocationMapper) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        this.datamanager = datamanager;
        this.investmentAllocationMapper = investmentAllocationMapper;
        this.ibbotsonDataLow = new IbbotsonEntries();
        this.ibbotsonDataMedium = new IbbotsonEntries();
        this.ibbotsonDataHigh = new IbbotsonEntries();
        this.mStepLoadingTime = 1300L;
        this.mLiveData = new MutableLiveData<>();
    }

    public void reset() {
        this.portfolioPreviewStateRiskLow = null;
        this.portfolioPreviewStateRiskMedium = null;
        this.portfolioPreviewStateRiskHigh = null;
    }

    public final void setProductId(String productId) {
        String str;
        Intrinsics.checkNotNullParameter(productId, "productId");
        getManager().setValue(getKey(WIZARD_PARAM_PRODUCT_ID_KEY), productId);
        setParam(WIZARD_PARAM_PRODUCT_ID_KEY, productId);
        Product product = getProduct();
        switch (product == null ? -1 : WhenMappings.$EnumSwitchMapping$0[product.ordinal()]) {
            case -1:
            case 12:
            case 13:
                str = null;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                str = PortfolioManagementType.ADVISORY.getCreationKey();
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                str = PortfolioManagementType.DISCRETIONARY.getCreationKey();
                break;
            case 10:
            case 11:
                str = PortfolioManagementType.XO.getCreationKey();
                break;
        }
        if (str != null) {
            setManagement(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String getProductId() {
        Object param = getParam(WIZARD_PARAM_PRODUCT_ID_KEY);
        String str = param instanceof String ? (String) param : null;
        if (str == null) {
            return null;
        }
        Object value = getManager().getValue(getKey(WIZARD_PARAM_PRODUCT_ID_KEY));
        if (!Intrinsics.areEqual(value instanceof String ? (String) value : null, str)) {
            setProductId(str);
        }
        return str;
    }

    public final Product getProduct() {
        Product product;
        String productId = getProductId();
        Product[] values = Product.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                product = null;
                break;
            }
            product = values[i];
            Product product2 = product;
            if (productId != null && StringsKt.equals(productId, product2.getKey(), true)) {
                break;
            }
            i++;
        }
        return product;
    }

    /* compiled from: VMPortfolioPreview.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$SustainabilityUiState;", "", "alertLabel", "", "alertStyle", "Lcom/moneyfarm/ds/components/models/NotificationType;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/components/models/NotificationType;Lkotlin/jvm/functions/Function1;)V", "getAlertLabel", "()Ljava/lang/String;", "getAlertStyle", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class SustainabilityUiState {
        public static final int $stable = NotificationType.$stable;
        private final String alertLabel;
        private final NotificationType alertStyle;
        private final Function1<View, Unit> listener;

        public SustainabilityUiState() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SustainabilityUiState copy$default(SustainabilityUiState sustainabilityUiState, String str, NotificationType notificationType, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sustainabilityUiState.alertLabel;
            }
            if ((i & 2) != 0) {
                notificationType = sustainabilityUiState.alertStyle;
            }
            if ((i & 4) != 0) {
                function1 = sustainabilityUiState.listener;
            }
            return sustainabilityUiState.copy(str, notificationType, function1);
        }

        /* renamed from: component1, reason: from getter */
        public final String getAlertLabel() {
            return this.alertLabel;
        }

        /* renamed from: component2, reason: from getter */
        public final NotificationType getAlertStyle() {
            return this.alertStyle;
        }

        public final Function1<View, Unit> component3() {
            return this.listener;
        }

        public final SustainabilityUiState copy(String alertLabel, NotificationType alertStyle, Function1<? super View, Unit> listener) {
            return new SustainabilityUiState(alertLabel, alertStyle, listener);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SustainabilityUiState)) {
                return false;
            }
            SustainabilityUiState sustainabilityUiState = (SustainabilityUiState) other;
            return Intrinsics.areEqual(this.alertLabel, sustainabilityUiState.alertLabel) && Intrinsics.areEqual(this.alertStyle, sustainabilityUiState.alertStyle) && Intrinsics.areEqual(this.listener, sustainabilityUiState.listener);
        }

        public int hashCode() {
            String str = this.alertLabel;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            NotificationType notificationType = this.alertStyle;
            int hashCode2 = (hashCode + (notificationType == null ? 0 : notificationType.hashCode())) * 31;
            Function1<View, Unit> function1 = this.listener;
            return hashCode2 + (function1 != null ? function1.hashCode() : 0);
        }

        public String toString() {
            return "SustainabilityUiState(alertLabel=" + this.alertLabel + ", alertStyle=" + this.alertStyle + ", listener=" + this.listener + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SustainabilityUiState(String str, NotificationType notificationType, Function1<? super View, Unit> function1) {
            this.alertLabel = str;
            this.alertStyle = notificationType;
            this.listener = function1;
        }

        public /* synthetic */ SustainabilityUiState(String str, NotificationType notificationType, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : notificationType, (i & 4) != 0 ? null : function1);
        }

        public final String getAlertLabel() {
            return this.alertLabel;
        }

        public final NotificationType getAlertStyle() {
            return this.alertStyle;
        }

        public final Function1<View, Unit> getListener() {
            return this.listener;
        }
    }

    /* compiled from: VMPortfolioPreview.kt */
    @Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0002mnBË\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0017\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0017\u0012\u0006\u0010%\u001a\u00020&\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\u0004\b*\u0010+J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0007HÆ\u0003J\t\u0010U\u001a\u00020\tHÆ\u0003J\t\u0010V\u001a\u00020\u000bHÆ\u0003J\t\u0010W\u001a\u00020\rHÆ\u0003J\t\u0010X\u001a\u00020\u000fHÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010;J\t\u0010Z\u001a\u00020\u0012HÆ\u0003J\t\u0010[\u001a\u00020\u0014HÆ\u0003J\t\u0010\\\u001a\u00020\u0014HÆ\u0003J\u000f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010_\u001a\u00020\u001cHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010 HÆ\u0003J\u000f\u0010b\u001a\b\u0012\u0004\u0012\u00020\"0\u0017HÆ\u0003J\u000f\u0010c\u001a\b\u0012\u0004\u0012\u00020$0\u0017HÆ\u0003J\t\u0010d\u001a\u00020&HÆ\u0003J\u000f\u0010e\u001a\b\u0012\u0004\u0012\u00020)0(HÆ\u0003Jú\u0001\u0010f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00172\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00172\b\b\u0002\u0010%\u001a\u00020&2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(HÆ\u0001¢\u0006\u0002\u0010gJ\u0013\u0010h\u001a\u00020i2\b\u0010j\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010k\u001a\u00020\u0012HÖ\u0001J\t\u0010l\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bA\u0010@R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0017¢\u0006\b\n\u0000\u001a\u0004\bL\u0010CR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0017¢\u0006\b\n\u0000\u001a\u0004\bM\u0010CR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\b\n\u0000\u001a\u0004\bP\u0010Q¨\u0006o"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "", "proposalId", "", "portfolioType", "Lcom/moneyfarm/data/enum/PortfolioType;", "managementStrategy", "Lcom/moneyfarm/data/enum/PortfolioManagementType;", VMPortfolioPreview.WIZARD_PARAM_INVESTMENT_ALLOCATION_KEY, "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", VMPortfolioPreview.WIZARD_PARAM_INVESTMENT_STYLE_KEY, "Lcom/moneyfarm/data/enum/InvestmentStyle;", "portfolioRisk", "Lcom/moneyfarm/data/enum/PortfolioRisk;", "risk", "", "complexity", VMPortfolioPreview.WIZARD_PARAM_TIME_HORIZON_KEY, "", InstrumentTradingActivity.INITIAL_AMOUNT, "Ljava/math/BigDecimal;", "monthlyContribution", "performanceHistory", "", "Lcom/moneyfarm/data/legacy/PerformanceHistory;", "ibbotsonInfo", "Lcom/moneyfarm/data/legacy/IbbotsonInfo;", "composition", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "sippIllustration", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$SippIllustration;", "covipAlert", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$CovipAlert;", "components", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "selectedThemes", "Lcom/moneyfarm/sections/thematics/models/UITheme;", "expectedAnnualReturn", "", "getSustainabilityUiState", "Lkotlin/Function0;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$SustainabilityUiState;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/enum/PortfolioType;Lcom/moneyfarm/data/enum/PortfolioManagementType;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/enum/PortfolioRisk;JLjava/lang/Long;ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/List;Lcom/moneyfarm/data/legacy/IbbotsonInfo;Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$SippIllustration;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$CovipAlert;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Lkotlin/jvm/functions/Function0;)V", "getProposalId", "()Ljava/lang/String;", "getPortfolioType", "()Lcom/moneyfarm/data/enum/PortfolioType;", "getManagementStrategy", "()Lcom/moneyfarm/data/enum/PortfolioManagementType;", "getInvestmentAllocation", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "getPortfolioRisk", "()Lcom/moneyfarm/data/enum/PortfolioRisk;", "getRisk", "()J", "getComplexity", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTimeHorizon", "()I", "getInitialAmount", "()Ljava/math/BigDecimal;", "getMonthlyContribution", "getPerformanceHistory", "()Ljava/util/List;", "getIbbotsonInfo", "()Lcom/moneyfarm/data/legacy/IbbotsonInfo;", "getComposition", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "getSippIllustration", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$SippIllustration;", "getCovipAlert", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$CovipAlert;", "getComponents", "getSelectedThemes", "getExpectedAnnualReturn", "()Ljava/lang/Number;", "getGetSustainabilityUiState", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Lcom/moneyfarm/data/enum/PortfolioType;Lcom/moneyfarm/data/enum/PortfolioManagementType;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/enum/PortfolioRisk;JLjava/lang/Long;ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/List;Lcom/moneyfarm/data/legacy/IbbotsonInfo;Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$SippIllustration;Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$CovipAlert;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Lkotlin/jvm/functions/Function0;)Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "SippIllustration", "CovipAlert", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PortfolioPreviewState {
        public static final int $stable = 8;
        private final Long complexity;
        private final List<PortfolioComponentsBreakdownView.ItemUI> components;
        private final PortfolioCompositionEntity composition;
        private final CovipAlert covipAlert;
        private final Number expectedAnnualReturn;
        private final Function0<SustainabilityUiState> getSustainabilityUiState;
        private final IbbotsonInfo ibbotsonInfo;
        private final BigDecimal initialAmount;
        private final InvestmentAllocationEntity investmentAllocation;
        private final InvestmentStyle investmentStyle;
        private final PortfolioManagementType managementStrategy;
        private final BigDecimal monthlyContribution;
        private final List<PerformanceHistory> performanceHistory;
        private final PortfolioRisk portfolioRisk;
        private final PortfolioType portfolioType;
        private final String proposalId;
        private final long risk;
        private final List<UITheme> selectedThemes;
        private final SippIllustration sippIllustration;
        private final int timeHorizon;

        public static /* synthetic */ PortfolioPreviewState copy$default(PortfolioPreviewState portfolioPreviewState, String str, PortfolioType portfolioType, PortfolioManagementType portfolioManagementType, InvestmentAllocationEntity investmentAllocationEntity, InvestmentStyle investmentStyle, PortfolioRisk portfolioRisk, long j, Long l, int i, BigDecimal bigDecimal, BigDecimal bigDecimal2, List list, IbbotsonInfo ibbotsonInfo, PortfolioCompositionEntity portfolioCompositionEntity, SippIllustration sippIllustration, CovipAlert covipAlert, List list2, List list3, Number number, Function0 function0, int i2, Object obj) {
            Function0 function02;
            Number number2;
            String str2 = (i2 & 1) != 0 ? portfolioPreviewState.proposalId : str;
            PortfolioType portfolioType2 = (i2 & 2) != 0 ? portfolioPreviewState.portfolioType : portfolioType;
            PortfolioManagementType portfolioManagementType2 = (i2 & 4) != 0 ? portfolioPreviewState.managementStrategy : portfolioManagementType;
            InvestmentAllocationEntity investmentAllocationEntity2 = (i2 & 8) != 0 ? portfolioPreviewState.investmentAllocation : investmentAllocationEntity;
            InvestmentStyle investmentStyle2 = (i2 & 16) != 0 ? portfolioPreviewState.investmentStyle : investmentStyle;
            PortfolioRisk portfolioRisk2 = (i2 & 32) != 0 ? portfolioPreviewState.portfolioRisk : portfolioRisk;
            long j2 = (i2 & 64) != 0 ? portfolioPreviewState.risk : j;
            Long l2 = (i2 & 128) != 0 ? portfolioPreviewState.complexity : l;
            int i3 = (i2 & 256) != 0 ? portfolioPreviewState.timeHorizon : i;
            BigDecimal bigDecimal3 = (i2 & 512) != 0 ? portfolioPreviewState.initialAmount : bigDecimal;
            BigDecimal bigDecimal4 = (i2 & 1024) != 0 ? portfolioPreviewState.monthlyContribution : bigDecimal2;
            List list4 = (i2 & 2048) != 0 ? portfolioPreviewState.performanceHistory : list;
            IbbotsonInfo ibbotsonInfo2 = (i2 & 4096) != 0 ? portfolioPreviewState.ibbotsonInfo : ibbotsonInfo;
            String str3 = str2;
            PortfolioCompositionEntity portfolioCompositionEntity2 = (i2 & 8192) != 0 ? portfolioPreviewState.composition : portfolioCompositionEntity;
            SippIllustration sippIllustration2 = (i2 & 16384) != 0 ? portfolioPreviewState.sippIllustration : sippIllustration;
            CovipAlert covipAlert2 = (i2 & 32768) != 0 ? portfolioPreviewState.covipAlert : covipAlert;
            List list5 = (i2 & 65536) != 0 ? portfolioPreviewState.components : list2;
            List list6 = (i2 & 131072) != 0 ? portfolioPreviewState.selectedThemes : list3;
            Number number3 = (i2 & 262144) != 0 ? portfolioPreviewState.expectedAnnualReturn : number;
            if ((i2 & 524288) != 0) {
                number2 = number3;
                function02 = portfolioPreviewState.getSustainabilityUiState;
            } else {
                function02 = function0;
                number2 = number3;
            }
            return portfolioPreviewState.copy(str3, portfolioType2, portfolioManagementType2, investmentAllocationEntity2, investmentStyle2, portfolioRisk2, j2, l2, i3, bigDecimal3, bigDecimal4, list4, ibbotsonInfo2, portfolioCompositionEntity2, sippIllustration2, covipAlert2, list5, list6, number2, function02);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProposalId() {
            return this.proposalId;
        }

        /* renamed from: component10, reason: from getter */
        public final BigDecimal getInitialAmount() {
            return this.initialAmount;
        }

        /* renamed from: component11, reason: from getter */
        public final BigDecimal getMonthlyContribution() {
            return this.monthlyContribution;
        }

        public final List<PerformanceHistory> component12() {
            return this.performanceHistory;
        }

        /* renamed from: component13, reason: from getter */
        public final IbbotsonInfo getIbbotsonInfo() {
            return this.ibbotsonInfo;
        }

        /* renamed from: component14, reason: from getter */
        public final PortfolioCompositionEntity getComposition() {
            return this.composition;
        }

        /* renamed from: component15, reason: from getter */
        public final SippIllustration getSippIllustration() {
            return this.sippIllustration;
        }

        /* renamed from: component16, reason: from getter */
        public final CovipAlert getCovipAlert() {
            return this.covipAlert;
        }

        public final List<PortfolioComponentsBreakdownView.ItemUI> component17() {
            return this.components;
        }

        public final List<UITheme> component18() {
            return this.selectedThemes;
        }

        /* renamed from: component19, reason: from getter */
        public final Number getExpectedAnnualReturn() {
            return this.expectedAnnualReturn;
        }

        /* renamed from: component2, reason: from getter */
        public final PortfolioType getPortfolioType() {
            return this.portfolioType;
        }

        public final Function0<SustainabilityUiState> component20() {
            return this.getSustainabilityUiState;
        }

        /* renamed from: component3, reason: from getter */
        public final PortfolioManagementType getManagementStrategy() {
            return this.managementStrategy;
        }

        /* renamed from: component4, reason: from getter */
        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        /* renamed from: component5, reason: from getter */
        public final InvestmentStyle getInvestmentStyle() {
            return this.investmentStyle;
        }

        /* renamed from: component6, reason: from getter */
        public final PortfolioRisk getPortfolioRisk() {
            return this.portfolioRisk;
        }

        /* renamed from: component7, reason: from getter */
        public final long getRisk() {
            return this.risk;
        }

        /* renamed from: component8, reason: from getter */
        public final Long getComplexity() {
            return this.complexity;
        }

        /* renamed from: component9, reason: from getter */
        public final int getTimeHorizon() {
            return this.timeHorizon;
        }

        public final PortfolioPreviewState copy(String proposalId, PortfolioType portfolioType, PortfolioManagementType managementStrategy, InvestmentAllocationEntity investmentAllocation, InvestmentStyle investmentStyle, PortfolioRisk portfolioRisk, long risk, Long complexity, int timeHorizon, BigDecimal initialAmount, BigDecimal monthlyContribution, List<PerformanceHistory> performanceHistory, IbbotsonInfo ibbotsonInfo, PortfolioCompositionEntity composition, SippIllustration sippIllustration, CovipAlert covipAlert, List<PortfolioComponentsBreakdownView.ItemUI> components, List<? extends UITheme> selectedThemes, Number expectedAnnualReturn, Function0<SustainabilityUiState> getSustainabilityUiState) {
            Intrinsics.checkNotNullParameter(managementStrategy, "managementStrategy");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(portfolioRisk, "portfolioRisk");
            Intrinsics.checkNotNullParameter(initialAmount, "initialAmount");
            Intrinsics.checkNotNullParameter(monthlyContribution, "monthlyContribution");
            Intrinsics.checkNotNullParameter(performanceHistory, "performanceHistory");
            Intrinsics.checkNotNullParameter(composition, "composition");
            Intrinsics.checkNotNullParameter(components, "components");
            Intrinsics.checkNotNullParameter(selectedThemes, "selectedThemes");
            Intrinsics.checkNotNullParameter(expectedAnnualReturn, "expectedAnnualReturn");
            Intrinsics.checkNotNullParameter(getSustainabilityUiState, "getSustainabilityUiState");
            return new PortfolioPreviewState(proposalId, portfolioType, managementStrategy, investmentAllocation, investmentStyle, portfolioRisk, risk, complexity, timeHorizon, initialAmount, monthlyContribution, performanceHistory, ibbotsonInfo, composition, sippIllustration, covipAlert, components, selectedThemes, expectedAnnualReturn, getSustainabilityUiState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioPreviewState)) {
                return false;
            }
            PortfolioPreviewState portfolioPreviewState = (PortfolioPreviewState) other;
            return Intrinsics.areEqual(this.proposalId, portfolioPreviewState.proposalId) && this.portfolioType == portfolioPreviewState.portfolioType && this.managementStrategy == portfolioPreviewState.managementStrategy && this.investmentAllocation == portfolioPreviewState.investmentAllocation && this.investmentStyle == portfolioPreviewState.investmentStyle && this.portfolioRisk == portfolioPreviewState.portfolioRisk && this.risk == portfolioPreviewState.risk && Intrinsics.areEqual(this.complexity, portfolioPreviewState.complexity) && this.timeHorizon == portfolioPreviewState.timeHorizon && Intrinsics.areEqual(this.initialAmount, portfolioPreviewState.initialAmount) && Intrinsics.areEqual(this.monthlyContribution, portfolioPreviewState.monthlyContribution) && Intrinsics.areEqual(this.performanceHistory, portfolioPreviewState.performanceHistory) && Intrinsics.areEqual(this.ibbotsonInfo, portfolioPreviewState.ibbotsonInfo) && Intrinsics.areEqual(this.composition, portfolioPreviewState.composition) && Intrinsics.areEqual(this.sippIllustration, portfolioPreviewState.sippIllustration) && Intrinsics.areEqual(this.covipAlert, portfolioPreviewState.covipAlert) && Intrinsics.areEqual(this.components, portfolioPreviewState.components) && Intrinsics.areEqual(this.selectedThemes, portfolioPreviewState.selectedThemes) && Intrinsics.areEqual(this.expectedAnnualReturn, portfolioPreviewState.expectedAnnualReturn) && Intrinsics.areEqual(this.getSustainabilityUiState, portfolioPreviewState.getSustainabilityUiState);
        }

        public int hashCode() {
            String str = this.proposalId;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            PortfolioType portfolioType = this.portfolioType;
            int hashCode2 = (((((((((((hashCode + (portfolioType == null ? 0 : portfolioType.hashCode())) * 31) + this.managementStrategy.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31) + this.investmentStyle.hashCode()) * 31) + this.portfolioRisk.hashCode()) * 31) + Long.hashCode(this.risk)) * 31;
            Long l = this.complexity;
            int hashCode3 = (((((((((hashCode2 + (l == null ? 0 : l.hashCode())) * 31) + Integer.hashCode(this.timeHorizon)) * 31) + this.initialAmount.hashCode()) * 31) + this.monthlyContribution.hashCode()) * 31) + this.performanceHistory.hashCode()) * 31;
            IbbotsonInfo ibbotsonInfo = this.ibbotsonInfo;
            int hashCode4 = (((hashCode3 + (ibbotsonInfo == null ? 0 : ibbotsonInfo.hashCode())) * 31) + this.composition.hashCode()) * 31;
            SippIllustration sippIllustration = this.sippIllustration;
            int hashCode5 = (hashCode4 + (sippIllustration == null ? 0 : sippIllustration.hashCode())) * 31;
            CovipAlert covipAlert = this.covipAlert;
            return ((((((((hashCode5 + (covipAlert != null ? covipAlert.hashCode() : 0)) * 31) + this.components.hashCode()) * 31) + this.selectedThemes.hashCode()) * 31) + this.expectedAnnualReturn.hashCode()) * 31) + this.getSustainabilityUiState.hashCode();
        }

        public String toString() {
            return "PortfolioPreviewState(proposalId=" + this.proposalId + ", portfolioType=" + this.portfolioType + ", managementStrategy=" + this.managementStrategy + ", investmentAllocation=" + this.investmentAllocation + ", investmentStyle=" + this.investmentStyle + ", portfolioRisk=" + this.portfolioRisk + ", risk=" + this.risk + ", complexity=" + this.complexity + ", timeHorizon=" + this.timeHorizon + ", initialAmount=" + this.initialAmount + ", monthlyContribution=" + this.monthlyContribution + ", performanceHistory=" + this.performanceHistory + ", ibbotsonInfo=" + this.ibbotsonInfo + ", composition=" + this.composition + ", sippIllustration=" + this.sippIllustration + ", covipAlert=" + this.covipAlert + ", components=" + this.components + ", selectedThemes=" + this.selectedThemes + ", expectedAnnualReturn=" + this.expectedAnnualReturn + ", getSustainabilityUiState=" + this.getSustainabilityUiState + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PortfolioPreviewState(String str, PortfolioType portfolioType, PortfolioManagementType managementStrategy, InvestmentAllocationEntity investmentAllocation, InvestmentStyle investmentStyle, PortfolioRisk portfolioRisk, long j, Long l, int i, BigDecimal initialAmount, BigDecimal monthlyContribution, List<PerformanceHistory> performanceHistory, IbbotsonInfo ibbotsonInfo, PortfolioCompositionEntity composition, SippIllustration sippIllustration, CovipAlert covipAlert, List<PortfolioComponentsBreakdownView.ItemUI> components, List<? extends UITheme> selectedThemes, Number expectedAnnualReturn, Function0<SustainabilityUiState> getSustainabilityUiState) {
            Intrinsics.checkNotNullParameter(managementStrategy, "managementStrategy");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(portfolioRisk, "portfolioRisk");
            Intrinsics.checkNotNullParameter(initialAmount, "initialAmount");
            Intrinsics.checkNotNullParameter(monthlyContribution, "monthlyContribution");
            Intrinsics.checkNotNullParameter(performanceHistory, "performanceHistory");
            Intrinsics.checkNotNullParameter(composition, "composition");
            Intrinsics.checkNotNullParameter(components, "components");
            Intrinsics.checkNotNullParameter(selectedThemes, "selectedThemes");
            Intrinsics.checkNotNullParameter(expectedAnnualReturn, "expectedAnnualReturn");
            Intrinsics.checkNotNullParameter(getSustainabilityUiState, "getSustainabilityUiState");
            this.proposalId = str;
            this.portfolioType = portfolioType;
            this.managementStrategy = managementStrategy;
            this.investmentAllocation = investmentAllocation;
            this.investmentStyle = investmentStyle;
            this.portfolioRisk = portfolioRisk;
            this.risk = j;
            this.complexity = l;
            this.timeHorizon = i;
            this.initialAmount = initialAmount;
            this.monthlyContribution = monthlyContribution;
            this.performanceHistory = performanceHistory;
            this.ibbotsonInfo = ibbotsonInfo;
            this.composition = composition;
            this.sippIllustration = sippIllustration;
            this.covipAlert = covipAlert;
            this.components = components;
            this.selectedThemes = selectedThemes;
            this.expectedAnnualReturn = expectedAnnualReturn;
            this.getSustainabilityUiState = getSustainabilityUiState;
        }

        public final String getProposalId() {
            return this.proposalId;
        }

        public final PortfolioType getPortfolioType() {
            return this.portfolioType;
        }

        public final PortfolioManagementType getManagementStrategy() {
            return this.managementStrategy;
        }

        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final InvestmentStyle getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final PortfolioRisk getPortfolioRisk() {
            return this.portfolioRisk;
        }

        public final long getRisk() {
            return this.risk;
        }

        public final Long getComplexity() {
            return this.complexity;
        }

        public final int getTimeHorizon() {
            return this.timeHorizon;
        }

        public final BigDecimal getInitialAmount() {
            return this.initialAmount;
        }

        public final BigDecimal getMonthlyContribution() {
            return this.monthlyContribution;
        }

        public final List<PerformanceHistory> getPerformanceHistory() {
            return this.performanceHistory;
        }

        public final IbbotsonInfo getIbbotsonInfo() {
            return this.ibbotsonInfo;
        }

        public final PortfolioCompositionEntity getComposition() {
            return this.composition;
        }

        public final SippIllustration getSippIllustration() {
            return this.sippIllustration;
        }

        public final CovipAlert getCovipAlert() {
            return this.covipAlert;
        }

        public final List<PortfolioComponentsBreakdownView.ItemUI> getComponents() {
            return this.components;
        }

        public final List<UITheme> getSelectedThemes() {
            return this.selectedThemes;
        }

        public final Number getExpectedAnnualReturn() {
            return this.expectedAnnualReturn;
        }

        public final Function0<SustainabilityUiState> getGetSustainabilityUiState() {
            return this.getSustainabilityUiState;
        }

        /* compiled from: VMPortfolioPreview.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$SippIllustration;", "", "retirementYear", "", "realContributionsToDate", "Ljava/math/BigDecimal;", "pensionWorth", "taxFree", "annuityIncomeWithPCLS", "<init>", "(ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getRetirementYear", "()I", "getRealContributionsToDate", "()Ljava/math/BigDecimal;", "getPensionWorth", "getTaxFree", "getAnnuityIncomeWithPCLS", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class SippIllustration {
            public static final int $stable = 8;
            private final BigDecimal annuityIncomeWithPCLS;
            private final BigDecimal pensionWorth;
            private final BigDecimal realContributionsToDate;
            private final int retirementYear;
            private final BigDecimal taxFree;

            public static /* synthetic */ SippIllustration copy$default(SippIllustration sippIllustration, int i, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = sippIllustration.retirementYear;
                }
                if ((i2 & 2) != 0) {
                    bigDecimal = sippIllustration.realContributionsToDate;
                }
                if ((i2 & 4) != 0) {
                    bigDecimal2 = sippIllustration.pensionWorth;
                }
                if ((i2 & 8) != 0) {
                    bigDecimal3 = sippIllustration.taxFree;
                }
                if ((i2 & 16) != 0) {
                    bigDecimal4 = sippIllustration.annuityIncomeWithPCLS;
                }
                BigDecimal bigDecimal5 = bigDecimal4;
                BigDecimal bigDecimal6 = bigDecimal2;
                return sippIllustration.copy(i, bigDecimal, bigDecimal6, bigDecimal3, bigDecimal5);
            }

            /* renamed from: component1, reason: from getter */
            public final int getRetirementYear() {
                return this.retirementYear;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getRealContributionsToDate() {
                return this.realContributionsToDate;
            }

            /* renamed from: component3, reason: from getter */
            public final BigDecimal getPensionWorth() {
                return this.pensionWorth;
            }

            /* renamed from: component4, reason: from getter */
            public final BigDecimal getTaxFree() {
                return this.taxFree;
            }

            /* renamed from: component5, reason: from getter */
            public final BigDecimal getAnnuityIncomeWithPCLS() {
                return this.annuityIncomeWithPCLS;
            }

            public final SippIllustration copy(int retirementYear, BigDecimal realContributionsToDate, BigDecimal pensionWorth, BigDecimal taxFree, BigDecimal annuityIncomeWithPCLS) {
                Intrinsics.checkNotNullParameter(realContributionsToDate, "realContributionsToDate");
                Intrinsics.checkNotNullParameter(pensionWorth, "pensionWorth");
                Intrinsics.checkNotNullParameter(taxFree, "taxFree");
                Intrinsics.checkNotNullParameter(annuityIncomeWithPCLS, "annuityIncomeWithPCLS");
                return new SippIllustration(retirementYear, realContributionsToDate, pensionWorth, taxFree, annuityIncomeWithPCLS);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SippIllustration)) {
                    return false;
                }
                SippIllustration sippIllustration = (SippIllustration) other;
                return this.retirementYear == sippIllustration.retirementYear && Intrinsics.areEqual(this.realContributionsToDate, sippIllustration.realContributionsToDate) && Intrinsics.areEqual(this.pensionWorth, sippIllustration.pensionWorth) && Intrinsics.areEqual(this.taxFree, sippIllustration.taxFree) && Intrinsics.areEqual(this.annuityIncomeWithPCLS, sippIllustration.annuityIncomeWithPCLS);
            }

            public int hashCode() {
                return (((((((Integer.hashCode(this.retirementYear) * 31) + this.realContributionsToDate.hashCode()) * 31) + this.pensionWorth.hashCode()) * 31) + this.taxFree.hashCode()) * 31) + this.annuityIncomeWithPCLS.hashCode();
            }

            public String toString() {
                return "SippIllustration(retirementYear=" + this.retirementYear + ", realContributionsToDate=" + this.realContributionsToDate + ", pensionWorth=" + this.pensionWorth + ", taxFree=" + this.taxFree + ", annuityIncomeWithPCLS=" + this.annuityIncomeWithPCLS + ")";
            }

            public SippIllustration(int i, BigDecimal realContributionsToDate, BigDecimal pensionWorth, BigDecimal taxFree, BigDecimal annuityIncomeWithPCLS) {
                Intrinsics.checkNotNullParameter(realContributionsToDate, "realContributionsToDate");
                Intrinsics.checkNotNullParameter(pensionWorth, "pensionWorth");
                Intrinsics.checkNotNullParameter(taxFree, "taxFree");
                Intrinsics.checkNotNullParameter(annuityIncomeWithPCLS, "annuityIncomeWithPCLS");
                this.retirementYear = i;
                this.realContributionsToDate = realContributionsToDate;
                this.pensionWorth = pensionWorth;
                this.taxFree = taxFree;
                this.annuityIncomeWithPCLS = annuityIncomeWithPCLS;
            }

            public final BigDecimal getAnnuityIncomeWithPCLS() {
                return this.annuityIncomeWithPCLS;
            }

            public final BigDecimal getPensionWorth() {
                return this.pensionWorth;
            }

            public final BigDecimal getRealContributionsToDate() {
                return this.realContributionsToDate;
            }

            public final int getRetirementYear() {
                return this.retirementYear;
            }

            public final BigDecimal getTaxFree() {
                return this.taxFree;
            }
        }

        /* compiled from: VMPortfolioPreview.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$CovipAlert;", "", "label", "", "style", "Lcom/moneyfarm/ds/components/models/NotificationType;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/components/models/NotificationType;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class CovipAlert {
            public static final int $stable = NotificationType.$stable;
            private final String label;
            private final NotificationType style;

            public static /* synthetic */ CovipAlert copy$default(CovipAlert covipAlert, String str, NotificationType notificationType, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = covipAlert.label;
                }
                if ((i & 2) != 0) {
                    notificationType = covipAlert.style;
                }
                return covipAlert.copy(str, notificationType);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final NotificationType getStyle() {
                return this.style;
            }

            public final CovipAlert copy(String label, NotificationType style) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(style, "style");
                return new CovipAlert(label, style);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CovipAlert)) {
                    return false;
                }
                CovipAlert covipAlert = (CovipAlert) other;
                return Intrinsics.areEqual(this.label, covipAlert.label) && Intrinsics.areEqual(this.style, covipAlert.style);
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.style.hashCode();
            }

            public String toString() {
                return "CovipAlert(label=" + this.label + ", style=" + this.style + ")";
            }

            public CovipAlert(String label, NotificationType style) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(style, "style");
                this.label = label;
                this.style = style;
            }

            public final String getLabel() {
                return this.label;
            }

            public final NotificationType getStyle() {
                return this.style;
            }
        }
    }

    /* compiled from: VMPortfolioPreview.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J?\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b#J\b\u0010$\u001a\u00020 H\u0002J\r\u0010%\u001a\u00020\u001eH\u0000¢\u0006\u0002\b&R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\b¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$IbbotsonEntries;", "", "<init>", "()V", "perc0975", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$IbbotsonEntries$Entry;", "getPerc0975", "()Ljava/util/List;", "perc0725", "getPerc0725", "perc0275", "getPerc0275", "perc0025", "getPerc0025", "mean", "getMean", "investedAmount", "getInvestedAmount", "getEntries", "", "serie", "Lcom/moneyfarm/data/legacy/IbbotsonInfo$ProjectedValue;", "startYear", "", "yearsShown", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "contribution", "scaleEntries", "", "setEntries", "", "ibbotsonInfo", "Lcom/moneyfarm/data/legacy/IbbotsonInfo;", "setEntries$app_playStoreRelease", "clear", "isEmpty", "isEmpty$app_playStoreRelease", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class IbbotsonEntries {
        public static final int $stable = 8;
        private final List<Entry> perc0975 = new ArrayList();
        private final List<Entry> perc0725 = new ArrayList();
        private final List<Entry> perc0275 = new ArrayList();
        private final List<Entry> perc0025 = new ArrayList();
        private final List<Entry> mean = new ArrayList();
        private final List<Entry> investedAmount = new ArrayList();

        /* compiled from: VMPortfolioPreview.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$IbbotsonEntries$Entry;", "", "x", "", "y", "data", "<init>", "(FFLjava/lang/Object;)V", "getX", "()F", "getY", "getData", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Entry {
            public static final int $stable = 8;
            private final Object data;
            private final float x;
            private final float y;

            public static /* synthetic */ Entry copy$default(Entry entry, float f, float f2, Object obj, int i, Object obj2) {
                if ((i & 1) != 0) {
                    f = entry.x;
                }
                if ((i & 2) != 0) {
                    f2 = entry.y;
                }
                if ((i & 4) != 0) {
                    obj = entry.data;
                }
                return entry.copy(f, f2, obj);
            }

            /* renamed from: component1, reason: from getter */
            public final float getX() {
                return this.x;
            }

            /* renamed from: component2, reason: from getter */
            public final float getY() {
                return this.y;
            }

            /* renamed from: component3, reason: from getter */
            public final Object getData() {
                return this.data;
            }

            public final Entry copy(float x, float y, Object data) {
                return new Entry(x, y, data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Entry)) {
                    return false;
                }
                Entry entry = (Entry) other;
                return Float.compare(this.x, entry.x) == 0 && Float.compare(this.y, entry.y) == 0 && Intrinsics.areEqual(this.data, entry.data);
            }

            public int hashCode() {
                int hashCode = ((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31;
                Object obj = this.data;
                return hashCode + (obj == null ? 0 : obj.hashCode());
            }

            public String toString() {
                return "Entry(x=" + this.x + ", y=" + this.y + ", data=" + this.data + ")";
            }

            public Entry(float f, float f2, Object obj) {
                this.x = f;
                this.y = f2;
                this.data = obj;
            }

            public /* synthetic */ Entry(float f, float f2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(f, f2, (i & 4) != 0 ? null : obj);
            }

            public final Object getData() {
                return this.data;
            }

            public final float getX() {
                return this.x;
            }

            public final float getY() {
                return this.y;
            }
        }

        public final List<Entry> getPerc0975() {
            return this.perc0975;
        }

        public final List<Entry> getPerc0725() {
            return this.perc0725;
        }

        public final List<Entry> getPerc0275() {
            return this.perc0275;
        }

        public final List<Entry> getPerc0025() {
            return this.perc0025;
        }

        public final List<Entry> getMean() {
            return this.mean;
        }

        public final List<Entry> getInvestedAmount() {
            return this.investedAmount;
        }

        private final List<Entry> getEntries(List<IbbotsonInfo.ProjectedValue> serie, int startYear, int yearsShown, double amount, double contribution, boolean scaleEntries) {
            int i = 0;
            List<IbbotsonInfo.ProjectedValue> subList = serie.subList(0, Math.min(yearsShown, serie.size()));
            if (scaleEntries) {
                subList = IbbotsonInfo.INSTANCE.scaleSerie(subList, amount, contribution);
            }
            List<IbbotsonInfo.ProjectedValue> list = subList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                IbbotsonInfo.ProjectedValue projectedValue = (IbbotsonInfo.ProjectedValue) obj;
                arrayList.add(new Entry(startYear + i, (float) projectedValue.getMarketValue(), projectedValue));
                i = i2;
            }
            return arrayList;
        }

        public final void setEntries$app_playStoreRelease(IbbotsonInfo ibbotsonInfo, int startYear, int yearsShown, double amount, double contribution, boolean scaleEntries) {
            clear();
            if (ibbotsonInfo == null || !IbbotsonInfo.INSTANCE.isValid(ibbotsonInfo)) {
                return;
            }
            this.perc0975.addAll(getEntries(ibbotsonInfo.getPerc0975(), startYear, yearsShown, amount, contribution, scaleEntries));
            this.perc0725.addAll(getEntries(ibbotsonInfo.getPerc0725(), startYear, yearsShown, amount, contribution, scaleEntries));
            this.perc0275.addAll(getEntries(ibbotsonInfo.getPerc0275(), startYear, yearsShown, amount, contribution, scaleEntries));
            this.perc0025.addAll(getEntries(ibbotsonInfo.getPerc0025(), startYear, yearsShown, amount, contribution, scaleEntries));
            this.mean.addAll(getEntries(ibbotsonInfo.getMean(), startYear, yearsShown, amount, contribution, scaleEntries));
            List<Entry> list = this.investedAmount;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < yearsShown; i++) {
                IbbotsonInfo.ProjectedValue projectedValue = new IbbotsonInfo.ProjectedValue(0.0d, (i * 12 * contribution) + amount);
                arrayList.add(new Entry(startYear + i, (float) projectedValue.getMarketValue(), projectedValue));
            }
            list.addAll(arrayList);
        }

        private final void clear() {
            this.perc0975.clear();
            this.perc0725.clear();
            this.perc0275.clear();
            this.perc0025.clear();
            this.mean.clear();
            this.investedAmount.clear();
        }

        public final boolean isEmpty$app_playStoreRelease() {
            return this.perc0975.isEmpty() || this.perc0725.isEmpty() || this.perc0275.isEmpty() || this.perc0025.isEmpty() || this.mean.isEmpty() || this.investedAmount.isEmpty();
        }
    }

    public final String getExpectedReturnsV0Title() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17863getWizardComponentPortfolioPreviewGraphExpectedP0TitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getExpectedReturnsV0Subtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17862x948ccd28(), new MfSParam[0]);
    }

    public final String getExpectedReturnsV0Performance() {
        Number expectedAnnualReturn;
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        PortfolioPreviewState portfolioPreviewState = this.selectedPortfolioPreviewState;
        return MfStringUtils.formatPercentage$default(mfStringUtils, Double.valueOf((portfolioPreviewState == null || (expectedAnnualReturn = portfolioPreviewState.getExpectedAnnualReturn()) == null) ? 0.0d : expectedAnnualReturn.doubleValue()), false, 2, null);
    }

    public final String getExpectedReturnsV0DescriptionCollapsed() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17861xc55ddcf0(), new MfSParam[0]);
    }

    public final String getExpectedReturnsV0DescriptionExpanded() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17860x6d552694(), new MfSParam[0]);
    }

    public final List<WizardNotification> getWizardNotifications() {
        return this.wizardNotifications;
    }

    public final void setWizardNotifications(List<WizardNotification> list) {
        this.wizardNotifications = list;
    }

    public final IbbotsonEntries getIbbotsonDataLow() {
        return this.ibbotsonDataLow;
    }

    public final IbbotsonEntries getIbbotsonDataMedium() {
        return this.ibbotsonDataMedium;
    }

    public final IbbotsonEntries getIbbotsonDataHigh() {
        return this.ibbotsonDataHigh;
    }

    public final long getMStepLoadingTime() {
        return this.mStepLoadingTime;
    }

    public final PortfolioPreviewState getPortfolioPreviewStateRiskLow() {
        return this.portfolioPreviewStateRiskLow;
    }

    public final void setPortfolioPreviewStateRiskLow(PortfolioPreviewState portfolioPreviewState) {
        this.portfolioPreviewStateRiskLow = portfolioPreviewState;
    }

    public final PortfolioPreviewState getPortfolioPreviewStateRiskMedium() {
        return this.portfolioPreviewStateRiskMedium;
    }

    public final void setPortfolioPreviewStateRiskMedium(PortfolioPreviewState portfolioPreviewState) {
        this.portfolioPreviewStateRiskMedium = portfolioPreviewState;
    }

    public final PortfolioPreviewState getPortfolioPreviewStateRiskHigh() {
        return this.portfolioPreviewStateRiskHigh;
    }

    public final void setPortfolioPreviewStateRiskHigh(PortfolioPreviewState portfolioPreviewState) {
        this.portfolioPreviewStateRiskHigh = portfolioPreviewState;
    }

    /* compiled from: VMPortfolioPreview.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData;", "", "PreviewStateData", "UnsuitableData", "LoadingData", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData$LoadingData;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData$PreviewStateData;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData$UnsuitableData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface ResultData {

        /* compiled from: VMPortfolioPreview.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData$PreviewStateData;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData;", "state", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "<init>", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;)V", "getState", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreviewStateData implements ResultData {
            public static final int $stable = 8;
            private final PortfolioPreviewState state;

            public static /* synthetic */ PreviewStateData copy$default(PreviewStateData previewStateData, PortfolioPreviewState portfolioPreviewState, int i, Object obj) {
                if ((i & 1) != 0) {
                    portfolioPreviewState = previewStateData.state;
                }
                return previewStateData.copy(portfolioPreviewState);
            }

            /* renamed from: component1, reason: from getter */
            public final PortfolioPreviewState getState() {
                return this.state;
            }

            public final PreviewStateData copy(PortfolioPreviewState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                return new PreviewStateData(state);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PreviewStateData) && Intrinsics.areEqual(this.state, ((PreviewStateData) other).state);
            }

            public int hashCode() {
                return this.state.hashCode();
            }

            public String toString() {
                return "PreviewStateData(state=" + this.state + ")";
            }

            public PreviewStateData(PortfolioPreviewState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                this.state = state;
            }

            public final PortfolioPreviewState getState() {
                return this.state;
            }
        }

        /* compiled from: VMPortfolioPreview.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001e\u001a\u00020\fHÖ\u0001R)\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData$UnsuitableData;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData;", "onBackAction", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/Pair;)V", "getOnBackAction", "()Lkotlin/Pair;", "headerTitle", "", "getHeaderTitle", "()Ljava/lang/String;", "headerMarkdown", "getHeaderMarkdown", "backButtonLabel", "getBackButtonLabel", "headerImage", "", "getHeaderImage", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class UnsuitableData implements ResultData {
            public static final int $stable = 8;
            private final String backButtonLabel;
            private final int headerImage;
            private final String headerMarkdown;
            private final String headerTitle;
            private final Pair<WizardAction, Function1<WizardAction, Unit>> onBackAction;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UnsuitableData copy$default(UnsuitableData unsuitableData, Pair pair, int i, Object obj) {
                if ((i & 1) != 0) {
                    pair = unsuitableData.onBackAction;
                }
                return unsuitableData.copy(pair);
            }

            public final Pair<WizardAction, Function1<WizardAction, Unit>> component1() {
                return this.onBackAction;
            }

            public final UnsuitableData copy(Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> onBackAction) {
                Intrinsics.checkNotNullParameter(onBackAction, "onBackAction");
                return new UnsuitableData(onBackAction);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnsuitableData) && Intrinsics.areEqual(this.onBackAction, ((UnsuitableData) other).onBackAction);
            }

            public int hashCode() {
                return this.onBackAction.hashCode();
            }

            public String toString() {
                return "UnsuitableData(onBackAction=" + this.onBackAction + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public UnsuitableData(Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> onBackAction) {
                Intrinsics.checkNotNullParameter(onBackAction, "onBackAction");
                this.onBackAction = onBackAction;
                this.headerTitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17961getWizardComponentPortfolioPreviewUnsuitableHeaderTitleJxLJQgU(), new MfSParam[0]);
                this.headerMarkdown = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17960xcefa7e9e(), new MfSParam[0]);
                this.backButtonLabel = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17959getWizardComponentPortfolioPreviewUnsuitableCtaBackJxLJQgU(), new MfSParam[0]);
                this.headerImage = R.drawable.illustration_review_portfolio;
            }

            public final Pair<WizardAction, Function1<WizardAction, Unit>> getOnBackAction() {
                return this.onBackAction;
            }

            public final String getHeaderTitle() {
                return this.headerTitle;
            }

            public final String getHeaderMarkdown() {
                return this.headerMarkdown;
            }

            public final String getBackButtonLabel() {
                return this.backButtonLabel;
            }

            public final int getHeaderImage() {
                return this.headerImage;
            }
        }

        /* compiled from: VMPortfolioPreview.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JK\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020\u0018HÖ\u0001J\t\u0010<\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010#\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010%\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010'\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0011\u0010)\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010+\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0011\u0010-\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0013\u0010/\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001e¨\u0006="}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData$LoadingData;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData;", "show", "", "step1Type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "step2Type", "step3Type", "step4Type", "stepErrorCtaCallback", "Lkotlin/Function0;", "", "<init>", "(ZLcom/moneyfarm/ds/components/models/NotificationType;Lcom/moneyfarm/ds/components/models/NotificationType;Lcom/moneyfarm/ds/components/models/NotificationType;Lcom/moneyfarm/ds/components/models/NotificationType;Lkotlin/jvm/functions/Function0;)V", "getShow", "()Z", "getStep1Type", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getStep2Type", "getStep3Type", "getStep4Type", "getStepErrorCtaCallback", "()Lkotlin/jvm/functions/Function0;", "headerImage", "", "getHeaderImage", "()I", "headerTitle", "", "getHeaderTitle", "()Ljava/lang/String;", "step1Title", "getStep1Title", "step1Subtitle", "getStep1Subtitle", "step2Title", "getStep2Title", "step2Subtitle", "getStep2Subtitle", "step3Title", "getStep3Title", "step3Subtitle", "getStep3Subtitle", "step4Title", "getStep4Title", "step4Subtitle", "getStep4Subtitle", "step4CtaLabel", "getStep4CtaLabel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class LoadingData implements ResultData {
            public static final int $stable = ((NotificationType.$stable | NotificationType.$stable) | NotificationType.$stable) | NotificationType.$stable;
            private final int headerImage;
            private final String headerTitle;
            private final boolean show;
            private final String step1Subtitle;
            private final String step1Title;
            private final NotificationType step1Type;
            private final String step2Subtitle;
            private final String step2Title;
            private final NotificationType step2Type;
            private final String step3Subtitle;
            private final String step3Title;
            private final NotificationType step3Type;
            private final String step4CtaLabel;
            private final String step4Subtitle;
            private final String step4Title;
            private final NotificationType step4Type;
            private final Function0<Unit> stepErrorCtaCallback;

            public static /* synthetic */ LoadingData copy$default(LoadingData loadingData, boolean z, NotificationType notificationType, NotificationType notificationType2, NotificationType notificationType3, NotificationType notificationType4, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = loadingData.show;
                }
                if ((i & 2) != 0) {
                    notificationType = loadingData.step1Type;
                }
                if ((i & 4) != 0) {
                    notificationType2 = loadingData.step2Type;
                }
                if ((i & 8) != 0) {
                    notificationType3 = loadingData.step3Type;
                }
                if ((i & 16) != 0) {
                    notificationType4 = loadingData.step4Type;
                }
                if ((i & 32) != 0) {
                    function0 = loadingData.stepErrorCtaCallback;
                }
                NotificationType notificationType5 = notificationType4;
                Function0 function02 = function0;
                return loadingData.copy(z, notificationType, notificationType2, notificationType3, notificationType5, function02);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getShow() {
                return this.show;
            }

            /* renamed from: component2, reason: from getter */
            public final NotificationType getStep1Type() {
                return this.step1Type;
            }

            /* renamed from: component3, reason: from getter */
            public final NotificationType getStep2Type() {
                return this.step2Type;
            }

            /* renamed from: component4, reason: from getter */
            public final NotificationType getStep3Type() {
                return this.step3Type;
            }

            /* renamed from: component5, reason: from getter */
            public final NotificationType getStep4Type() {
                return this.step4Type;
            }

            public final Function0<Unit> component6() {
                return this.stepErrorCtaCallback;
            }

            public final LoadingData copy(boolean show, NotificationType step1Type, NotificationType step2Type, NotificationType step3Type, NotificationType step4Type, Function0<Unit> stepErrorCtaCallback) {
                Intrinsics.checkNotNullParameter(step1Type, "step1Type");
                Intrinsics.checkNotNullParameter(step2Type, "step2Type");
                Intrinsics.checkNotNullParameter(step3Type, "step3Type");
                Intrinsics.checkNotNullParameter(step4Type, "step4Type");
                Intrinsics.checkNotNullParameter(stepErrorCtaCallback, "stepErrorCtaCallback");
                return new LoadingData(show, step1Type, step2Type, step3Type, step4Type, stepErrorCtaCallback);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadingData)) {
                    return false;
                }
                LoadingData loadingData = (LoadingData) other;
                return this.show == loadingData.show && Intrinsics.areEqual(this.step1Type, loadingData.step1Type) && Intrinsics.areEqual(this.step2Type, loadingData.step2Type) && Intrinsics.areEqual(this.step3Type, loadingData.step3Type) && Intrinsics.areEqual(this.step4Type, loadingData.step4Type) && Intrinsics.areEqual(this.stepErrorCtaCallback, loadingData.stepErrorCtaCallback);
            }

            public int hashCode() {
                return (((((((((Boolean.hashCode(this.show) * 31) + this.step1Type.hashCode()) * 31) + this.step2Type.hashCode()) * 31) + this.step3Type.hashCode()) * 31) + this.step4Type.hashCode()) * 31) + this.stepErrorCtaCallback.hashCode();
            }

            public String toString() {
                return "LoadingData(show=" + this.show + ", step1Type=" + this.step1Type + ", step2Type=" + this.step2Type + ", step3Type=" + this.step3Type + ", step4Type=" + this.step4Type + ", stepErrorCtaCallback=" + this.stepErrorCtaCallback + ")";
            }

            public LoadingData(boolean z, NotificationType step1Type, NotificationType step2Type, NotificationType step3Type, NotificationType step4Type, Function0<Unit> stepErrorCtaCallback) {
                Intrinsics.checkNotNullParameter(step1Type, "step1Type");
                Intrinsics.checkNotNullParameter(step2Type, "step2Type");
                Intrinsics.checkNotNullParameter(step3Type, "step3Type");
                Intrinsics.checkNotNullParameter(step4Type, "step4Type");
                Intrinsics.checkNotNullParameter(stepErrorCtaCallback, "stepErrorCtaCallback");
                this.show = z;
                this.step1Type = step1Type;
                this.step2Type = step2Type;
                this.step3Type = step3Type;
                this.step4Type = step4Type;
                this.stepErrorCtaCallback = stepErrorCtaCallback;
                this.headerImage = R.drawable.illustration_portfolio_preview_loading;
                this.headerTitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17877getWizardComponentPortfolioPreviewLoadingHeaderTitleJxLJQgU(), new MfSParam[0]);
                this.step1Title = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17879getWizardComponentPortfolioPreviewLoadingStep1TitleJxLJQgU(), new MfSParam[0]);
                this.step1Subtitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17878getWizardComponentPortfolioPreviewLoadingStep1SubtitleJxLJQgU(), new MfSParam[0]);
                this.step2Title = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17881getWizardComponentPortfolioPreviewLoadingStep2TitleJxLJQgU(), new MfSParam[0]);
                this.step2Subtitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17880getWizardComponentPortfolioPreviewLoadingStep2SubtitleJxLJQgU(), new MfSParam[0]);
                this.step3Title = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17883getWizardComponentPortfolioPreviewLoadingStep3TitleJxLJQgU(), new MfSParam[0]);
                this.step3Subtitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17882getWizardComponentPortfolioPreviewLoadingStep3SubtitleJxLJQgU(), new MfSParam[0]);
                if (Intrinsics.areEqual(step4Type, NotificationType.Error.INSTANCE)) {
                    this.step4Title = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17888getWizardComponentPortfolioPreviewLoadingStepErrorTitleJxLJQgU(), new MfSParam[0]);
                    this.step4Subtitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17887xd160455a(), new MfSParam[0]);
                    this.step4CtaLabel = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17886getWizardComponentPortfolioPreviewLoadingStepErrorCtaJxLJQgU(), new MfSParam[0]);
                } else {
                    this.step4Title = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17885getWizardComponentPortfolioPreviewLoadingStep4TitleJxLJQgU(), new MfSParam[0]);
                    this.step4Subtitle = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17884getWizardComponentPortfolioPreviewLoadingStep4SubtitleJxLJQgU(), new MfSParam[0]);
                    this.step4CtaLabel = null;
                }
            }

            public final boolean getShow() {
                return this.show;
            }

            public /* synthetic */ LoadingData(boolean z, NotificationType.Loader loader, NotificationType.Loader loader2, NotificationType.Loader loader3, NotificationType.Loader loader4, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? NotificationType.Loader.INSTANCE : loader, (i & 4) != 0 ? NotificationType.Loader.INSTANCE : loader2, (i & 8) != 0 ? NotificationType.Loader.INSTANCE : loader3, (i & 16) != 0 ? NotificationType.Loader.INSTANCE : loader4, function0);
            }

            public final NotificationType getStep1Type() {
                return this.step1Type;
            }

            public final NotificationType getStep2Type() {
                return this.step2Type;
            }

            public final NotificationType getStep3Type() {
                return this.step3Type;
            }

            public final NotificationType getStep4Type() {
                return this.step4Type;
            }

            public final Function0<Unit> getStepErrorCtaCallback() {
                return this.stepErrorCtaCallback;
            }

            public final int getHeaderImage() {
                return this.headerImage;
            }

            public final String getHeaderTitle() {
                return this.headerTitle;
            }

            public final String getStep1Title() {
                return this.step1Title;
            }

            public final String getStep1Subtitle() {
                return this.step1Subtitle;
            }

            public final String getStep2Title() {
                return this.step2Title;
            }

            public final String getStep2Subtitle() {
                return this.step2Subtitle;
            }

            public final String getStep3Title() {
                return this.step3Title;
            }

            public final String getStep3Subtitle() {
                return this.step3Subtitle;
            }

            public final String getStep4Title() {
                return this.step4Title;
            }

            public final String getStep4Subtitle() {
                return this.step4Subtitle;
            }

            public final String getStep4CtaLabel() {
                return this.step4CtaLabel;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MutableLiveData<LiveDataResult<ResultData>> getMLiveData() {
        return this.mLiveData;
    }

    public final LiveData<LiveDataResult<ResultData>> getLiveData() {
        return this.mLiveData;
    }

    public void selectState(PortfolioPreviewState portfolioPreviewState) {
        this.selectedPortfolioPreviewState = portfolioPreviewState;
    }

    /* renamed from: selectedState, reason: from getter */
    public final PortfolioPreviewState getSelectedPortfolioPreviewState() {
        return this.selectedPortfolioPreviewState;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public void onClearStorage() {
        getManager().setValue(getKey(WIZARD_PARAM_MANAGEMENT_STRATEGY_KEY), null);
        getManager().setValue(getKey(WIZARD_PARAM_PRODUCT_ID_KEY), null);
    }

    public final BigDecimal getInitialAmount() {
        PortfolioType portfolioType = getPortfolioType();
        int i = portfolioType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[portfolioType.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return getOneTimePersonal();
        }
        if (i == 5) {
            BigDecimal add = getOneTimeTransfer().add(getOneTimeEmployer());
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            BigDecimal add2 = add.add(getOneTimePersonal());
            Intrinsics.checkNotNullExpressionValue(add2, "add(...)");
            return add2;
        }
        BigDecimal valueOf = BigDecimal.valueOf(0.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }

    public final BigDecimal getMonthlyContribution() {
        PortfolioType portfolioType = getPortfolioType();
        int i = portfolioType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[portfolioType.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return getMonthlyPersonal();
        }
        if (i == 5) {
            BigDecimal add = getMonthlyEmployer().add(getMonthlyPersonal());
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            return add;
        }
        BigDecimal valueOf = BigDecimal.valueOf(0.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }

    public final void setManagement(String management) {
        Intrinsics.checkNotNullParameter(management, "management");
        getManager().setValue(getKey(WIZARD_PARAM_MANAGEMENT_STRATEGY_KEY), management);
    }

    public final void setDefaultManagement() {
        setManagement(getManagement().getCreationKey());
    }

    public final Beneficiary getPortfolioBeneficiary() {
        Object m22924constructorimpl;
        Object m22924constructorimpl2;
        Object param = getParam(WIZARD_PARAM_BENEFICIARY_KEY);
        Map map = param instanceof Map ? (Map) param : null;
        if (map == null) {
            return null;
        }
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        String simpleName = Reflection.getOrCreateKotlinClass(map.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = AbstractJsonLexerKt.NULL;
        }
        String str = simpleName;
        try {
            Result.Companion companion = Result.INSTANCE;
            Json kotlinxJson = serializationUtils.getKotlinxJson();
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))))), map));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl != null) {
            String json = SerializationUtils.INSTANCE.getGson().toJson(map);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            m22924constructorimpl = json;
        }
        String str2 = (String) m22924constructorimpl;
        SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
        Type type = new TypeToken<Beneficiary>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview$getPortfolioBeneficiary$$inlined$toDataClass$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
            kotlinxJson2.getSerializersModule();
            m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(Beneficiary.INSTANCE.serializer(), str2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
        if (m22927exceptionOrNullimpl2 != null) {
            Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str2, type);
            SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
            SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
            String simpleName2 = Reflection.getOrCreateKotlinClass(Beneficiary.class).getSimpleName();
            if (simpleName2 == null) {
                simpleName2 = "Unknown";
            }
            SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName2, m22927exceptionOrNullimpl2, null, fromJson, null, 40, null);
            m22924constructorimpl2 = fromJson;
        }
        return (Beneficiary) m22924constructorimpl2;
    }

    public final int getTimeHorizon() {
        Object param = getParam(WIZARD_PARAM_TIME_HORIZON_KEY);
        Long l = param instanceof Long ? (Long) param : null;
        if (l != null) {
            return (int) l.longValue();
        }
        return 0;
    }

    public final BigDecimal getOneTimePersonal() {
        Object param = getParam(WIZARD_PARAM_ONE_TIME_PERSONAL_KEY);
        Double d = param instanceof Double ? (Double) param : null;
        BigDecimal valueOf = BigDecimal.valueOf(d != null ? d.doubleValue() : 0.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }

    public final BigDecimal getMonthlyPersonal() {
        Object param = getParam(WIZARD_PARAM_MONTHLY_PERSONAL_KEY);
        Double d = param instanceof Double ? (Double) param : null;
        BigDecimal valueOf = BigDecimal.valueOf(d != null ? d.doubleValue() : 0.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }

    public final BigDecimal getOneTimeEmployer() {
        Object param = getParam(WIZARD_PARAM_ONE_TIME_EMPLOYER_KEY);
        Double d = param instanceof Double ? (Double) param : null;
        BigDecimal valueOf = BigDecimal.valueOf(d != null ? d.doubleValue() : 0.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }

    public final BigDecimal getMonthlyEmployer() {
        Object param = getParam(WIZARD_PARAM_MONTHLY_EMPLOYER_KEY);
        Double d = param instanceof Double ? (Double) param : null;
        BigDecimal valueOf = BigDecimal.valueOf(d != null ? d.doubleValue() : 0.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }

    public final BigDecimal getOneTimeTransfer() {
        Object param = getParam(WIZARD_PARAM_ONE_TIME_TRANSFER_KEY);
        Double d = param instanceof Double ? (Double) param : null;
        BigDecimal valueOf = BigDecimal.valueOf(d != null ? d.doubleValue() : 0.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }

    public final boolean getPortfolioIsDraft() {
        Object param = getParam(WIZARD_PARAM_PORTFOLIO_IS_DRAFT_KEY);
        Boolean bool = param instanceof Boolean ? (Boolean) param : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final String getRawManagement() {
        Object value = getManager().getValue(getKey(WIZARD_PARAM_MANAGEMENT_STRATEGY_KEY));
        if (value == null) {
            value = getParam(WIZARD_PARAM_MANAGEMENT_STRATEGY_KEY);
        }
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public final PortfolioManagementType getManagement() {
        Object obj;
        Iterator<E> it = PortfolioManagementType.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.equals(((PortfolioManagementType) obj).getCreationKey(), getRawManagement(), true)) {
                break;
            }
        }
        PortfolioManagementType portfolioManagementType = (PortfolioManagementType) obj;
        return portfolioManagementType == null ? PortfolioManagementType.DISCRETIONARY : portfolioManagementType;
    }

    public final String getTimeHorizonStep() {
        Object param = getParam(WIZARD_PARAM_TIME_HORIZON_STEP_KEY);
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    public final String getAmountStep() {
        Object param = getParam(WIZARD_PARAM_AMOUNT_STEP_KEY);
        if (param instanceof String) {
            return (String) param;
        }
        return null;
    }

    private final int getYear(PerformanceHistory item) {
        Calendar calendar = Calendar.getInstance();
        Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(item != null ? item.getDate() : null);
        if (parseServerDate != null) {
            calendar.setTime(parseServerDate);
        }
        return calendar.get(1);
    }

    public final List<PerformanceHistory> getValidatedPerformanceHistory(PortfolioRisk risk) {
        List<PerformanceHistory> performanceHistory;
        Intrinsics.checkNotNullParameter(risk, "risk");
        int i = WhenMappings.$EnumSwitchMapping$2[risk.ordinal()];
        if (i == 1) {
            PortfolioPreviewState portfolioPreviewState = this.portfolioPreviewStateRiskLow;
            if (portfolioPreviewState != null) {
                performanceHistory = portfolioPreviewState.getPerformanceHistory();
            }
            performanceHistory = null;
        } else if (i == 2) {
            PortfolioPreviewState portfolioPreviewState2 = this.portfolioPreviewStateRiskMedium;
            if (portfolioPreviewState2 != null) {
                performanceHistory = portfolioPreviewState2.getPerformanceHistory();
            }
            performanceHistory = null;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            PortfolioPreviewState portfolioPreviewState3 = this.portfolioPreviewStateRiskHigh;
            if (portfolioPreviewState3 != null) {
                performanceHistory = portfolioPreviewState3.getPerformanceHistory();
            }
            performanceHistory = null;
        }
        if (performanceHistory == null) {
            performanceHistory = CollectionsKt.emptyList();
        }
        List<PerformanceHistory> mutableList = CollectionsKt.toMutableList((Collection) performanceHistory);
        PerformanceHistory performanceHistory2 = (PerformanceHistory) CollectionsKt.firstOrNull((List) mutableList);
        Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(performanceHistory2 != null ? performanceHistory2.getDate() : null);
        if (parseServerDate == null) {
            return CollectionsKt.emptyList();
        }
        long time = parseServerDate.getTime();
        PerformanceHistory performanceHistory3 = (PerformanceHistory) CollectionsKt.lastOrNull((List) mutableList);
        Date parseServerDate2 = MfStringUtils.INSTANCE.parseServerDate(performanceHistory3 != null ? performanceHistory3.getDate() : null);
        if (parseServerDate2 != null) {
            return parseServerDate2.getTime() - time >= 31536000000L ? mutableList : CollectionsKt.emptyList();
        }
        return CollectionsKt.emptyList();
    }

    public final boolean isSuitabilityUpRisk() {
        return getInvestmentAllocation() == InvestmentAllocationEntity.Fixed && this.portfolioPreviewStateRiskLow == null && this.portfolioPreviewStateRiskMedium == null && this.portfolioPreviewStateRiskHigh != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final PortfolioRisk getCompatibleRiskLevel(PortfolioRisk risk) {
        Intrinsics.checkNotNullParameter(risk, "risk");
        return (risk == PortfolioRisk.Medium && this.portfolioPreviewStateRiskMedium == null) ? getCompatibleRiskLevel(PortfolioRisk.High) : (risk == PortfolioRisk.High && this.portfolioPreviewStateRiskHigh == null) ? getCompatibleRiskLevel(PortfolioRisk.Low) : (risk == PortfolioRisk.Low && this.portfolioPreviewStateRiskLow == null) ? getCompatibleRiskLevel(PortfolioRisk.Medium) : risk;
    }

    private final List<Pair<Integer, Double>> getPerformanceData(List<PerformanceHistory> items) {
        PerformanceHistory performanceHistory;
        int i = Calendar.getInstance().get(1);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (hashSet.add(Integer.valueOf(getYear((PerformanceHistory) obj)))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        for (Object obj2 : arrayList2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PerformanceHistory performanceHistory2 = (PerformanceHistory) obj2;
            if (i2 == CollectionsKt.getLastIndex(arrayList2)) {
                performanceHistory = (PerformanceHistory) CollectionsKt.last((List) items);
            } else {
                performanceHistory = (PerformanceHistory) arrayList2.get(i3);
            }
            int year = getYear(performanceHistory2);
            if (year != i) {
                double d = 1;
                arrayList3.add(TuplesKt.to(Integer.valueOf(year), Double.valueOf(((performanceHistory.getPerformance() + d) / (performanceHistory2.getPerformance() + d)) - d)));
            }
            i2 = i3;
        }
        if (arrayList3.isEmpty()) {
            Integer valueOf = Integer.valueOf(getYear((PerformanceHistory) CollectionsKt.getOrNull(arrayList2, 0)));
            PerformanceHistory performanceHistory3 = (PerformanceHistory) CollectionsKt.getOrNull(arrayList2, 0);
            arrayList3.add(TuplesKt.to(valueOf, Double.valueOf(performanceHistory3 != null ? performanceHistory3.getPerformance() : 0.0d)));
        }
        return arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Pair<Integer, Double> getPerformance(PerformanceHistory[] performanceHistory, boolean bestPerformance) {
        Intrinsics.checkNotNullParameter(performanceHistory, "performanceHistory");
        List<Pair<Integer, Double>> performanceData = getPerformanceData(ArraysKt.toList(performanceHistory));
        if (bestPerformance) {
            Iterator<T> it = performanceData.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                next = (Pair) next;
                if (((Number) pair.getSecond()).doubleValue() > ((Number) next.getSecond()).doubleValue()) {
                    next = pair;
                }
            }
            return (Pair) next;
        }
        Iterator<T> it2 = performanceData.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next2 = it2.next();
        while (it2.hasNext()) {
            Pair pair2 = (Pair) it2.next();
            next2 = (Pair) next2;
            if (((Number) pair2.getSecond()).doubleValue() < ((Number) next2.getSecond()).doubleValue()) {
                next2 = pair2;
            }
        }
        return (Pair) next2;
    }

    public final double getAnnualisedPerformance(PerformanceHistory[] performanceHistory, PerformanceHistory selectedItem) {
        Intrinsics.checkNotNullParameter(performanceHistory, "performanceHistory");
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        PerformanceHistory performanceHistory2 = (PerformanceHistory) ArraysKt.getOrNull(performanceHistory, 0);
        Date parseServerDate = mfStringUtils.parseServerDate(performanceHistory2 != null ? performanceHistory2.getDate() : null);
        long time = parseServerDate != null ? parseServerDate.getTime() : 0L;
        Date parseServerDate2 = MfStringUtils.INSTANCE.parseServerDate(selectedItem.getDate());
        long convert = TimeUnit.DAYS.convert((parseServerDate2 != null ? parseServerDate2.getTime() : 0L) - time, TimeUnit.MILLISECONDS);
        if (convert < 365) {
            return selectedItem.getPerformance();
        }
        double d = 1;
        return Math.pow(selectedItem.getPerformance() + d, 365.0d / convert) - d;
    }

    public final int maxIbbotsonYears(int maxYears) {
        IbbotsonInfo ibbotsonInfo;
        List<IbbotsonInfo.ProjectedValue> mean;
        IbbotsonInfo ibbotsonInfo2;
        List<IbbotsonInfo.ProjectedValue> mean2;
        IbbotsonInfo ibbotsonInfo3;
        List<IbbotsonInfo.ProjectedValue> mean3;
        PortfolioPreviewState portfolioPreviewState = this.portfolioPreviewStateRiskLow;
        Integer num = null;
        Integer valueOf = (portfolioPreviewState == null || (ibbotsonInfo3 = portfolioPreviewState.getIbbotsonInfo()) == null || (mean3 = ibbotsonInfo3.getMean()) == null) ? null : Integer.valueOf(mean3.size());
        PortfolioPreviewState portfolioPreviewState2 = this.portfolioPreviewStateRiskMedium;
        Integer valueOf2 = (portfolioPreviewState2 == null || (ibbotsonInfo2 = portfolioPreviewState2.getIbbotsonInfo()) == null || (mean2 = ibbotsonInfo2.getMean()) == null) ? null : Integer.valueOf(mean2.size());
        PortfolioPreviewState portfolioPreviewState3 = this.portfolioPreviewStateRiskHigh;
        if (portfolioPreviewState3 != null && (ibbotsonInfo = portfolioPreviewState3.getIbbotsonInfo()) != null && (mean = ibbotsonInfo.getMean()) != null) {
            num = Integer.valueOf(mean.size());
        }
        Integer num2 = (Integer) CollectionsKt.minOrNull((Iterable) ArraysKt.filterNotNull(new Integer[]{valueOf, valueOf2, num}));
        return Math.min(maxYears, num2 != null ? num2.intValue() : 0);
    }

    public final void setupEntries(int startYear, int yearsShown, double amount, double contribution) {
        IbbotsonEntries ibbotsonEntries = this.ibbotsonDataLow;
        PortfolioPreviewState portfolioPreviewState = this.portfolioPreviewStateRiskLow;
        ibbotsonEntries.setEntries$app_playStoreRelease(portfolioPreviewState != null ? portfolioPreviewState.getIbbotsonInfo() : null, startYear, yearsShown, amount, contribution, getScaleIbbotsonEntries());
        IbbotsonEntries ibbotsonEntries2 = this.ibbotsonDataMedium;
        PortfolioPreviewState portfolioPreviewState2 = this.portfolioPreviewStateRiskMedium;
        ibbotsonEntries2.setEntries$app_playStoreRelease(portfolioPreviewState2 != null ? portfolioPreviewState2.getIbbotsonInfo() : null, startYear, yearsShown, amount, contribution, getScaleIbbotsonEntries());
        IbbotsonEntries ibbotsonEntries3 = this.ibbotsonDataHigh;
        PortfolioPreviewState portfolioPreviewState3 = this.portfolioPreviewStateRiskHigh;
        ibbotsonEntries3.setEntries$app_playStoreRelease(portfolioPreviewState3 != null ? portfolioPreviewState3.getIbbotsonInfo() : null, startYear, yearsShown, amount, contribution, getScaleIbbotsonEntries());
    }

    public final boolean areEntriesEmpty() {
        return this.ibbotsonDataLow.isEmpty$app_playStoreRelease() && this.ibbotsonDataMedium.isEmpty$app_playStoreRelease() && this.ibbotsonDataHigh.isEmpty$app_playStoreRelease();
    }

    public final InvestmentStyle getInvestmentStyle() {
        Object param = getParam(WIZARD_PARAM_INVESTMENT_STYLE_KEY);
        InvestmentStyle investmentStyle = null;
        String str = param instanceof String ? (String) param : null;
        InvestmentStyle[] values = InvestmentStyle.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            InvestmentStyle investmentStyle2 = values[i];
            InvestmentStyle investmentStyle3 = investmentStyle2;
            if (str != null && StringsKt.equals(str, investmentStyle3.getKey(), true)) {
                investmentStyle = investmentStyle2;
                break;
            }
            i++;
        }
        InvestmentStyle investmentStyle4 = investmentStyle;
        return investmentStyle4 == null ? InvestmentStyle.INSTANCE.getDEFAULT() : investmentStyle4;
    }

    public final InvestmentAllocationEntity getInvestmentAllocation() {
        Object param = getParam(WIZARD_PARAM_INVESTMENT_ALLOCATION_KEY);
        InvestmentAllocation investmentAllocation = null;
        String str = param instanceof String ? (String) param : null;
        InvestmentAllocation[] values = InvestmentAllocation.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            InvestmentAllocation investmentAllocation2 = values[i];
            InvestmentAllocation investmentAllocation3 = investmentAllocation2;
            if (str != null && StringsKt.equals(str, investmentAllocation3.getKey(), true)) {
                investmentAllocation = investmentAllocation2;
                break;
            }
            i++;
        }
        InvestmentAllocation investmentAllocation4 = investmentAllocation;
        if (investmentAllocation4 == null) {
            investmentAllocation4 = InvestmentAllocation.INSTANCE.getDEFAULT();
        }
        return this.investmentAllocationMapper.mapFrom(investmentAllocation4);
    }

    /* renamed from: getInvestmentAllocationDescriptionKey-2ABpdfo, reason: not valid java name */
    public final String m21204getInvestmentAllocationDescriptionKey2ABpdfo() {
        if (this.datamanager.getPlatform() != Platform.UK || getInvestmentStyle() == InvestmentStyle.Cash) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$3[getInvestmentAllocation().ordinal()];
        if (i == 1) {
            return MfSSmithersKey.INSTANCE.m17901xcceac7ed();
        }
        if (i == 2) {
            return MfSSmithersKey.INSTANCE.m17904x4e6d6622();
        }
        if (i == 3) {
            return MfSSmithersKey.INSTANCE.m17904x4e6d6622();
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return MfSSmithersKey.INSTANCE.m17904x4e6d6622();
    }

    public final String getPortfolioPreviewTitle() {
        String m17896x50f45272;
        MfS.Companion companion = MfS.INSTANCE;
        PortfolioType portfolioType = getPortfolioType();
        int i = portfolioType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[portfolioType.ordinal()];
        if (i == 1) {
            int i2 = WhenMappings.$EnumSwitchMapping$4[getManagement().ordinal()];
            if (i2 == 1) {
                m17896x50f45272 = MfSSmithersKey.INSTANCE.m17896x50f45272();
            } else if (i2 == 2) {
                m17896x50f45272 = MfSSmithersKey.INSTANCE.m17897xc5d65485();
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                m17896x50f45272 = MfSSmithersKey.INSTANCE.m17897xc5d65485();
            }
        } else if (i == 2) {
            m17896x50f45272 = MfSSmithersKey.INSTANCE.m17898getWizardComponentPortfolioPreviewPortfolioISATitleJxLJQgU();
        } else if (i == 3) {
            m17896x50f45272 = MfSSmithersKey.INSTANCE.m17907getWizardComponentPortfolioPreviewPortfolioJISATitleJxLJQgU();
        } else if (i == 4) {
            m17896x50f45272 = MfSSmithersKey.INSTANCE.m17909getWizardComponentPortfolioPreviewPortfolioPIPTitleJxLJQgU();
        } else {
            m17896x50f45272 = i != 5 ? null : MfSSmithersKey.INSTANCE.m17910getWizardComponentPortfolioPreviewPortfolioSIPPTitleJxLJQgU();
        }
        return companion.m12700smithersCeaDx_A(m17896x50f45272, new MfSParam[0]);
    }

    public final int getStoryAdvantagesMFMTrustPilotIndex() {
        return AdvantagesMFM.INSTANCE.getTrustPilotIndex(this.datamanager.getPlatformEntity());
    }

    public final List<StoryCardsSlider.StoryCardItem> getStoryAdvantagesMFM() {
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.PortfolioPreviewStories())) {
            return AdvantagesMFM.INSTANCE.getStory(this.datamanager.getPlatformEntity());
        }
        return null;
    }

    public final Pair<String, List<StoryCardsSlider.StoryCardItem>> getStoryAdvantagesByProductType() {
        PortfolioType portfolioType = getPortfolioType();
        if (portfolioType == null) {
            return null;
        }
        if (!(portfolioType == PortfolioType.GIA && getManagement() == PortfolioManagementType.ADVISORY) && FeatureProviders.INSTANCE.isEnabled(new Feature.PortfolioPreviewStories())) {
            return ProductAdvantagesMFM.INSTANCE.getProductStories(portfolioType, this.datamanager.getPlatformEntity());
        }
        return null;
    }

    public final void trackSupportEvent() {
        String str = getWizardFlowInfo().getTrackingPrefix() + "-support-selected";
        getManager().track(new TrackableEvent.WizardEventAction(new WizardEvent(str, "wizard-" + getWizardFlowInfo().getWizardId(), str, (Map) null, 8, (DefaultConstructorMarker) null)));
    }
}
