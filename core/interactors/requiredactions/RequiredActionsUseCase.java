package com.moneyfarm.core.interactors.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.core.model.BankAccountValidationOption;
import com.moneyfarm.data.publicApi.payment.PaymentOrderStatus;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.MessageData;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import defpackage.isNotAttached;
import defpackage.read;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: RequiredActionsUseCase.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 02\u00020\u0001:\u0003./0BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J@\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087B¢\u0006\u0002\u0010$J,\u0010%\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087@¢\u0006\u0002\u0010&J0\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087@¢\u0006\u0002\u0010&J,\u0010(\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087@¢\u0006\u0002\u0010&J,\u0010)\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087@¢\u0006\u0002\u0010&J,\u0010*\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087@¢\u0006\u0002\u0010&J,\u0010+\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087@¢\u0006\u0002\u0010&J<\u0010,\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0087@¢\u0006\u0002\u0010$J,\u0010-\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0082@¢\u0006\u0002\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase;", "", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "pensionRepository", "Lcom/moneyfarm/domain/repository/PensionRepository;", "pensionInboxRepository", "Lcom/moneyfarm/domain/repository/PensionInboxRepository;", "sippRepository", "Lcom/moneyfarm/domain/repository/SippRepository;", "pensionsUseCase", "Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;", "foreignTaxFormRepository", "Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/PaymentRepository;Lcom/moneyfarm/domain/repository/PensionRepository;Lcom/moneyfarm/domain/repository/PensionInboxRepository;Lcom/moneyfarm/domain/repository/SippRepository;Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lkotlinx/coroutines/CoroutineDispatcher;)V", "useCaseScope", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "appRouterNavigationLiveEvent", "Lcom/hadilq/liveevent/LiveEvent;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "showBottomSheetWithOptionsLiveEvent", "Lcom/moneyfarm/MfViewModel$SelectionDetailedBottomSheetUI;", "activityEventLiveEvent", "Lcom/moneyfarm/MfViewModel$ActivityEvent;", "(Lcom/hadilq/liveevent/LiveEvent;Lcom/hadilq/liveevent/LiveEvent;Lcom/hadilq/liveevent/LiveEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMfa", "(Lcom/hadilq/liveevent/LiveEvent;Lcom/hadilq/liveevent/LiveEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPendingBankTransfers", "fetchPensionOnHoldNoSipp", "fetchPensionNewInboxMessages", "fetchPensionPendingFindCheckTransfer", "fetchPersonalDetailsUpdate", "fetchVerifyBankAccount", "fetchW8BenFormEligibility", "ActionsOrder", "Action", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RequiredActionsUseCase {
    private final Datamanager dataManager;
    private final ForeignTaxFormRepository foreignTaxFormRepository;
    private final PaymentRepository paymentRepository;
    private final PensionInboxRepository pensionInboxRepository;
    private final PensionRepository pensionRepository;
    private final PensionsUseCase pensionsUseCase;
    private final SippRepository sippRepository;
    private final Trackers trackers;
    private final CoroutineScope useCaseScope;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: RequiredActionsUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionsOrder.values().length];
            try {
                iArr[ActionsOrder.Mfa.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActionsOrder.PendingBankTransfer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ActionsOrder.PensionOnHoldNoSipp.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ActionsOrder.PensionNewInboxMessages.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ActionsOrder.PensionPendingFindCheckTransfer.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ActionsOrder.PersonalDetailsUpdate.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ActionsOrder.VerifyBankAccount.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ActionsOrder.W8BenForm.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RequiredActionsUseCase(UserDataSource userDataSource, PaymentRepository paymentRepository, PensionRepository pensionRepository, PensionInboxRepository pensionInboxRepository, SippRepository sippRepository, PensionsUseCase pensionsUseCase, ForeignTaxFormRepository foreignTaxFormRepository, Datamanager dataManager, Trackers trackers, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        Intrinsics.checkNotNullParameter(pensionRepository, "pensionRepository");
        Intrinsics.checkNotNullParameter(pensionInboxRepository, "pensionInboxRepository");
        Intrinsics.checkNotNullParameter(sippRepository, "sippRepository");
        Intrinsics.checkNotNullParameter(pensionsUseCase, "pensionsUseCase");
        Intrinsics.checkNotNullParameter(foreignTaxFormRepository, "foreignTaxFormRepository");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.userDataSource = userDataSource;
        this.paymentRepository = paymentRepository;
        this.pensionRepository = pensionRepository;
        this.pensionInboxRepository = pensionInboxRepository;
        this.sippRepository = sippRepository;
        this.pensionsUseCase = pensionsUseCase;
        this.foreignTaxFormRepository = foreignTaxFormRepository;
        this.dataManager = dataManager;
        this.trackers = trackers;
        this.useCaseScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dispatcher));
    }

    public /* synthetic */ RequiredActionsUseCase(UserDataSource userDataSource, PaymentRepository paymentRepository, PensionRepository pensionRepository, PensionInboxRepository pensionInboxRepository, SippRepository sippRepository, PensionsUseCase pensionsUseCase, ForeignTaxFormRepository foreignTaxFormRepository, Datamanager datamanager, Trackers trackers, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(userDataSource, paymentRepository, pensionRepository, pensionInboxRepository, sippRepository, pensionsUseCase, foreignTaxFormRepository, datamanager, trackers, (i & 512) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RequiredActionsUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$ActionsOrder;", "", "<init>", "(Ljava/lang/String;I)V", "PersonalDetailsUpdate", "Mfa", "VerifyBankAccount", "PensionOnHoldNoSipp", "PensionPendingFindCheckTransfer", "PensionNewInboxMessages", "PendingBankTransfer", "W8BenForm", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ActionsOrder {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ActionsOrder[] $VALUES;
        public static final ActionsOrder PersonalDetailsUpdate = new ActionsOrder("PersonalDetailsUpdate", 0);
        public static final ActionsOrder Mfa = new ActionsOrder("Mfa", 1);
        public static final ActionsOrder VerifyBankAccount = new ActionsOrder("VerifyBankAccount", 2);
        public static final ActionsOrder PensionOnHoldNoSipp = new ActionsOrder("PensionOnHoldNoSipp", 3);
        public static final ActionsOrder PensionPendingFindCheckTransfer = new ActionsOrder("PensionPendingFindCheckTransfer", 4);
        public static final ActionsOrder PensionNewInboxMessages = new ActionsOrder("PensionNewInboxMessages", 5);
        public static final ActionsOrder PendingBankTransfer = new ActionsOrder("PendingBankTransfer", 6);
        public static final ActionsOrder W8BenForm = new ActionsOrder("W8BenForm", 7);

        private static final /* synthetic */ ActionsOrder[] $values() {
            return new ActionsOrder[]{PersonalDetailsUpdate, Mfa, VerifyBankAccount, PensionOnHoldNoSipp, PensionPendingFindCheckTransfer, PensionNewInboxMessages, PendingBankTransfer, W8BenForm};
        }

        public static EnumEntries<ActionsOrder> getEntries() {
            return $ENTRIES;
        }

        public static ActionsOrder valueOf(String str) {
            return (ActionsOrder) Enum.valueOf(ActionsOrder.class, str);
        }

        public static ActionsOrder[] values() {
            return (ActionsOrder[]) $VALUES.clone();
        }

        private ActionsOrder(String str, int i) {
        }

        static {
            ActionsOrder[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: RequiredActionsUseCase.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "", "data", "Lcom/moneyfarm/ds/composables/MessageData;", "<init>", "(Lcom/moneyfarm/ds/composables/MessageData;)V", "getData", "()Lcom/moneyfarm/ds/composables/MessageData;", "MultipleActions", "Mfa", "PendingBankTransfer", "PensionOnHoldNoSipp", "PensionNewInboxMessages", "PensionPendingFindCheckTransfer", "PersonalDetailsUpdate", "VerifyBankAccount", "W8BenForm", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$Mfa;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$MultipleActions;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PendingBankTransfer;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PensionNewInboxMessages;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PensionOnHoldNoSipp;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PensionPendingFindCheckTransfer;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PersonalDetailsUpdate;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$VerifyBankAccount;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$W8BenForm;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class Action {
        public static final int $stable = MessageData.$stable;
        private final MessageData data;

        public /* synthetic */ Action(MessageData messageData, DefaultConstructorMarker defaultConstructorMarker) {
            this(messageData);
        }

        private Action(MessageData messageData) {
            this.data = messageData;
        }

        public final MessageData getData() {
            return this.data;
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$MultipleActions;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "actionsCount", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class MultipleActions extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MultipleActions(int i, Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16908getRequiredActionsMultipleTitleJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, i)), null, HugeIcons.INSTANCE.getIcon("megaphone-01"), onClick, 4, null), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$Mfa;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Mfa extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Mfa(Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16907getRequiredActionsMfaTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16906getRequiredActionsMfaDescriptionJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("shield-01"), onClick), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PendingBankTransfer;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/math/BigDecimal;Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class PendingBankTransfer extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PendingBankTransfer(BigDecimal amount, Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16912getRequiredActionsPaymentTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16911getRequiredActionsPaymentDescriptionJxLJQgU(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount, false, null, 6, null))), HugeIcons.INSTANCE.getIcon("payment-success-01"), onClick), null);
                Intrinsics.checkNotNullParameter(amount, "amount");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PensionOnHoldNoSipp;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class PensionOnHoldNoSipp extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PensionOnHoldNoSipp(Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16910getRequiredActionsOnHoldNoSippTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16909getRequiredActionsOnHoldNoSippDescriptionJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("payment-success-01"), onClick), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PensionNewInboxMessages;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "messagesCount", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class PensionNewInboxMessages extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PensionNewInboxMessages(int i, Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13472getDashboardRequiredActionsPensionInboxNewMessagesTitleJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, i)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13471xdc004cb2(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, i)), HugeIcons.INSTANCE.getIcon("bubble-chat"), onClick), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PensionPendingFindCheckTransfer;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class PensionPendingFindCheckTransfer extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PensionPendingFindCheckTransfer(Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13467getDashboardRequiredActionsFindCheckTransferPendingTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13466xcea296a3(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("filter-vertical"), onClick), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$PersonalDetailsUpdate;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class PersonalDetailsUpdate extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PersonalDetailsUpdate(Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16914getRequiredActionsPersonalDetailsUpdateTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16913getRequiredActionsPersonalDetailsUpdateDescriptionJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("user-square"), onClick), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$VerifyBankAccount;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class VerifyBankAccount extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VerifyBankAccount(Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16919getRequiredActionsVerifyBankAccountTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16918getRequiredActionsVerifyBankAccountDescriptionJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("bank"), onClick), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action$W8BenForm;", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class W8BenForm extends Action {
            public static final int $stable = MessageData.$stable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W8BenForm(Function0<Unit> onClick) {
                super(new MessageData(MessageData.Style.Default, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16921getRequiredActionsW8benTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16920getRequiredActionsW8benDescriptionJxLJQgU(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("globe"), onClick), null);
                Intrinsics.checkNotNullParameter(onClick, "onClick");
            }
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0306 -> B:12:0x0315). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x055f -> B:15:0x05d3). Please report as a decompilation issue!!! */
    public final java.lang.Object invoke(com.hadilq.liveevent.LiveEvent<com.moneyfarm.router.AppRoute.RouteTo> r21, com.hadilq.liveevent.LiveEvent<com.moneyfarm.MfViewModel.SelectionDetailedBottomSheetUI> r22, com.hadilq.liveevent.LiveEvent<com.moneyfarm.MfViewModel.ActivityEvent> r23, kotlin.coroutines.Continuation<? super java.util.List<? extends com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase.Action>> r24) {
        /*
            Method dump skipped, instructions count: 1548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase.invoke(com.hadilq.liveevent.LiveEvent, com.hadilq.liveevent.LiveEvent, com.hadilq.liveevent.LiveEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchMfa(final LiveEvent<AppRoute.RouteTo> liveEvent, final LiveEvent<MfViewModel.ActivityEvent> liveEvent2, Continuation<? super Action> continuation) {
        RequiredActionsUseCase$fetchMfa$1 requiredActionsUseCase$fetchMfa$1;
        int i;
        ApiResult.Success success;
        List list;
        if (continuation instanceof RequiredActionsUseCase$fetchMfa$1) {
            requiredActionsUseCase$fetchMfa$1 = (RequiredActionsUseCase$fetchMfa$1) continuation;
            if ((requiredActionsUseCase$fetchMfa$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchMfa$1.label -= Integer.MIN_VALUE;
                Object obj = requiredActionsUseCase$fetchMfa$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchMfa$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.ActionPanelMfa())) {
                        Datamanager datamanager = this.dataManager;
                        requiredActionsUseCase$fetchMfa$1.L$0 = liveEvent;
                        requiredActionsUseCase$fetchMfa$1.L$1 = liveEvent2;
                        requiredActionsUseCase$fetchMfa$1.label = 1;
                        obj = datamanager.getMFAEnrollments(requiredActionsUseCase$fetchMfa$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchMfa$1.L$1;
                liveEvent = (LiveEvent) requiredActionsUseCase$fetchMfa$1.L$0;
                ResultKt.throwOnFailure(obj);
                success = !(obj instanceof ApiResult.Success) ? (ApiResult.Success) obj : null;
                if (success != null && (list = (List) success.getValue()) != null && list.isEmpty()) {
                    return new Action.Mfa(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit fetchMfa$lambda$9;
                            fetchMfa$lambda$9 = RequiredActionsUseCase.fetchMfa$lambda$9(RequiredActionsUseCase.this, liveEvent2, liveEvent);
                            return fetchMfa$lambda$9;
                        }
                    });
                }
                return null;
            }
        }
        requiredActionsUseCase$fetchMfa$1 = new RequiredActionsUseCase$fetchMfa$1(this, continuation);
        Object obj2 = requiredActionsUseCase$fetchMfa$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchMfa$1.label;
        if (i != 0) {
        }
        if (!(obj2 instanceof ApiResult.Success)) {
        }
        if (success != null) {
            return new Action.Mfa(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit fetchMfa$lambda$9;
                    fetchMfa$lambda$9 = RequiredActionsUseCase.fetchMfa$lambda$9(RequiredActionsUseCase.this, liveEvent2, liveEvent);
                    return fetchMfa$lambda$9;
                }
            });
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchMfa$lambda$9(RequiredActionsUseCase requiredActionsUseCase, LiveEvent liveEvent, LiveEvent liveEvent2) {
        requiredActionsUseCase.trackers.trackEvent(new TrackableEvent.ActionPanelMfaSelected());
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToSecurityPage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPendingBankTransfers(LiveEvent<AppRoute.RouteTo> liveEvent, LiveEvent<MfViewModel.ActivityEvent> liveEvent2, Continuation<? super List<? extends Action>> continuation) {
        RequiredActionsUseCase$fetchPendingBankTransfers$1 requiredActionsUseCase$fetchPendingBankTransfers$1;
        Object coroutine_suspended;
        int i;
        List createListBuilder;
        int i2;
        Object paymentOrders;
        LiveEvent<MfViewModel.ActivityEvent> liveEvent3;
        List list;
        RequiredActionsUseCase$fetchPendingBankTransfers$2$1 requiredActionsUseCase$fetchPendingBankTransfers$2$1;
        List list2;
        if (continuation instanceof RequiredActionsUseCase$fetchPendingBankTransfers$1) {
            requiredActionsUseCase$fetchPendingBankTransfers$1 = (RequiredActionsUseCase$fetchPendingBankTransfers$1) continuation;
            if ((requiredActionsUseCase$fetchPendingBankTransfers$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchPendingBankTransfers$1.label -= Integer.MIN_VALUE;
                Object obj = requiredActionsUseCase$fetchPendingBankTransfers$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchPendingBankTransfers$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    createListBuilder = CollectionsKt.createListBuilder();
                    Datamanager datamanager = this.dataManager;
                    String[] strArr = {PaymentOrderStatus.Draft.getKey()};
                    requiredActionsUseCase$fetchPendingBankTransfers$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchPendingBankTransfers$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchPendingBankTransfers$1.L$2 = createListBuilder;
                    requiredActionsUseCase$fetchPendingBankTransfers$1.L$3 = createListBuilder;
                    i2 = 0;
                    requiredActionsUseCase$fetchPendingBankTransfers$1.I$0 = 0;
                    requiredActionsUseCase$fetchPendingBankTransfers$1.label = 1;
                    paymentOrders = datamanager.getPaymentOrders(strArr, requiredActionsUseCase$fetchPendingBankTransfers$1);
                    if (paymentOrders != coroutine_suspended) {
                        liveEvent3 = liveEvent2;
                        list = createListBuilder;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = requiredActionsUseCase$fetchPendingBankTransfers$1.I$0;
                    list2 = (List) requiredActionsUseCase$fetchPendingBankTransfers$1.L$2;
                    ResultKt.throwOnFailure(obj);
                    return CollectionsKt.build(list2);
                }
                int i4 = requiredActionsUseCase$fetchPendingBankTransfers$1.I$0;
                list = (List) requiredActionsUseCase$fetchPendingBankTransfers$1.L$3;
                List list3 = (List) requiredActionsUseCase$fetchPendingBankTransfers$1.L$2;
                liveEvent3 = (LiveEvent) requiredActionsUseCase$fetchPendingBankTransfers$1.L$1;
                LiveEvent<AppRoute.RouteTo> liveEvent4 = (LiveEvent) requiredActionsUseCase$fetchPendingBankTransfers$1.L$0;
                ResultKt.throwOnFailure(obj);
                paymentOrders = obj;
                createListBuilder = list3;
                i2 = i4;
                liveEvent = liveEvent4;
                requiredActionsUseCase$fetchPendingBankTransfers$2$1 = new RequiredActionsUseCase$fetchPendingBankTransfers$2$1(list, liveEvent3, liveEvent, null);
                requiredActionsUseCase$fetchPendingBankTransfers$1.L$0 = SpillingKt.nullOutSpilledVariable(liveEvent);
                requiredActionsUseCase$fetchPendingBankTransfers$1.L$1 = SpillingKt.nullOutSpilledVariable(liveEvent3);
                requiredActionsUseCase$fetchPendingBankTransfers$1.L$2 = createListBuilder;
                requiredActionsUseCase$fetchPendingBankTransfers$1.L$3 = SpillingKt.nullOutSpilledVariable(list);
                requiredActionsUseCase$fetchPendingBankTransfers$1.I$0 = i2;
                requiredActionsUseCase$fetchPendingBankTransfers$1.label = 2;
                if (((ApiResult) paymentOrders).tap(requiredActionsUseCase$fetchPendingBankTransfers$2$1, requiredActionsUseCase$fetchPendingBankTransfers$1) != coroutine_suspended) {
                    list2 = createListBuilder;
                    return CollectionsKt.build(list2);
                }
                return coroutine_suspended;
            }
        }
        requiredActionsUseCase$fetchPendingBankTransfers$1 = new RequiredActionsUseCase$fetchPendingBankTransfers$1(this, continuation);
        Object obj2 = requiredActionsUseCase$fetchPendingBankTransfers$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchPendingBankTransfers$1.label;
        if (i != 0) {
        }
        requiredActionsUseCase$fetchPendingBankTransfers$2$1 = new RequiredActionsUseCase$fetchPendingBankTransfers$2$1(list, liveEvent3, liveEvent, null);
        requiredActionsUseCase$fetchPendingBankTransfers$1.L$0 = SpillingKt.nullOutSpilledVariable(liveEvent);
        requiredActionsUseCase$fetchPendingBankTransfers$1.L$1 = SpillingKt.nullOutSpilledVariable(liveEvent3);
        requiredActionsUseCase$fetchPendingBankTransfers$1.L$2 = createListBuilder;
        requiredActionsUseCase$fetchPendingBankTransfers$1.L$3 = SpillingKt.nullOutSpilledVariable(list);
        requiredActionsUseCase$fetchPendingBankTransfers$1.I$0 = i2;
        requiredActionsUseCase$fetchPendingBankTransfers$1.label = 2;
        if (((ApiResult) paymentOrders).tap(requiredActionsUseCase$fetchPendingBankTransfers$2$1, requiredActionsUseCase$fetchPendingBankTransfers$1) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x005a, code lost:
    
        if (r10 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPensionOnHoldNoSipp(LiveEvent<AppRoute.RouteTo> liveEvent, LiveEvent<MfViewModel.ActivityEvent> liveEvent2, Continuation<? super Action> continuation) {
        RequiredActionsUseCase$fetchPensionOnHoldNoSipp$1 requiredActionsUseCase$fetchPensionOnHoldNoSipp$1;
        int i;
        UserEntity userEntity;
        final LiveEvent<AppRoute.RouteTo> liveEvent3;
        final LiveEvent<MfViewModel.ActivityEvent> liveEvent4;
        List list;
        Boolean bool;
        if (continuation instanceof RequiredActionsUseCase$fetchPensionOnHoldNoSipp$1) {
            requiredActionsUseCase$fetchPensionOnHoldNoSipp$1 = (RequiredActionsUseCase$fetchPensionOnHoldNoSipp$1) continuation;
            if ((requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.label -= Integer.MIN_VALUE;
                Object obj = requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.label;
                Action.PensionOnHoldNoSipp pensionOnHoldNoSipp = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.label = 1;
                    obj = userDataSource.getUser(requiredActionsUseCase$fetchPensionOnHoldNoSipp$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        liveEvent4 = (LiveEvent) requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$1;
                        liveEvent3 = (LiveEvent) requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        list = (List) ((Either) obj).getOrNull();
                        if (list == null) {
                            List list2 = list;
                            boolean z = false;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (((TransferEntity) it.next()).getStatus() == TransferEntity.Status.OnHold) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            bool = Boxing.boxBoolean(z);
                        } else {
                            bool = null;
                        }
                        if (!Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
                            bool = null;
                        }
                        if (bool != null) {
                            bool.booleanValue();
                            pensionOnHoldNoSipp = new Action.PensionOnHoldNoSipp(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit fetchPensionOnHoldNoSipp$lambda$14$lambda$13;
                                    fetchPensionOnHoldNoSipp$lambda$14$lambda$13 = RequiredActionsUseCase.fetchPensionOnHoldNoSipp$lambda$14$lambda$13(RequiredActionsUseCase.this, liveEvent4, liveEvent3);
                                    return fetchPensionOnHoldNoSipp$lambda$14$lambda$13;
                                }
                            });
                        }
                        return pensionOnHoldNoSipp;
                    }
                    liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$1;
                    liveEvent = (LiveEvent) requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                userEntity = (UserEntity) ((Either) obj).getOrNull();
                if ((userEntity == null ? userEntity.getPlatform() : null) == PlatformEntity.GB) {
                    return null;
                }
                SippRepository sippRepository = this.sippRepository;
                requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$0 = liveEvent;
                requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.L$1 = liveEvent2;
                requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.label = 2;
                obj = sippRepository.getSippTransfers(requiredActionsUseCase$fetchPensionOnHoldNoSipp$1);
                if (obj != coroutine_suspended) {
                    LiveEvent<MfViewModel.ActivityEvent> liveEvent5 = liveEvent2;
                    liveEvent3 = liveEvent;
                    liveEvent4 = liveEvent5;
                    list = (List) ((Either) obj).getOrNull();
                    if (list == null) {
                    }
                    if (!Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
                    }
                    if (bool != null) {
                    }
                    return pensionOnHoldNoSipp;
                }
                return coroutine_suspended;
            }
        }
        requiredActionsUseCase$fetchPensionOnHoldNoSipp$1 = new RequiredActionsUseCase$fetchPensionOnHoldNoSipp$1(this, continuation);
        Object obj2 = requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchPensionOnHoldNoSipp$1.label;
        Action.PensionOnHoldNoSipp pensionOnHoldNoSipp2 = null;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) obj2).getOrNull();
        if ((userEntity == null ? userEntity.getPlatform() : null) == PlatformEntity.GB) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchPensionOnHoldNoSipp$lambda$14$lambda$13(RequiredActionsUseCase requiredActionsUseCase, LiveEvent liveEvent, LiveEvent liveEvent2) {
        requiredActionsUseCase.trackers.trackEvent(new TrackableEvent.RequiredActionSelected(TrackableEvent.RequiredActionSelected.Action.SippOnHoldTransfer));
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToFundingDetailsSection(FundingDetailsActivity.Section.Transfers));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x005a, code lost:
    
        if (r10 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPensionNewInboxMessages(LiveEvent<AppRoute.RouteTo> liveEvent, LiveEvent<MfViewModel.ActivityEvent> liveEvent2, Continuation<? super Action> continuation) {
        RequiredActionsUseCase$fetchPensionNewInboxMessages$1 requiredActionsUseCase$fetchPensionNewInboxMessages$1;
        int i;
        UserEntity userEntity;
        final LiveEvent<AppRoute.RouteTo> liveEvent3;
        final LiveEvent<MfViewModel.ActivityEvent> liveEvent4;
        PaginateEntity paginateEntity;
        List items;
        List list;
        Iterator it;
        Integer boxInt;
        if (continuation instanceof RequiredActionsUseCase$fetchPensionNewInboxMessages$1) {
            requiredActionsUseCase$fetchPensionNewInboxMessages$1 = (RequiredActionsUseCase$fetchPensionNewInboxMessages$1) continuation;
            if ((requiredActionsUseCase$fetchPensionNewInboxMessages$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchPensionNewInboxMessages$1.label -= Integer.MIN_VALUE;
                Object obj = requiredActionsUseCase$fetchPensionNewInboxMessages$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchPensionNewInboxMessages$1.label;
                Action.PensionNewInboxMessages pensionNewInboxMessages = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchPensionNewInboxMessages$1.label = 1;
                    obj = userDataSource.getUser(requiredActionsUseCase$fetchPensionNewInboxMessages$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        liveEvent4 = (LiveEvent) requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$1;
                        liveEvent3 = (LiveEvent) requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        paginateEntity = (PaginateEntity) ((Either) obj).getOrNull();
                        if (paginateEntity != null && (items = paginateEntity.getItems()) != null) {
                            list = items;
                            int i2 = 0;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (((PensionConversationEntity) it.next()).getUnreadMessages() > 0 && (i2 = i2 + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                            }
                            boxInt = Boxing.boxInt(i2);
                            if (boxInt.intValue() <= 0) {
                                boxInt = null;
                            }
                            if (boxInt != null) {
                                pensionNewInboxMessages = new Action.PensionNewInboxMessages(boxInt.intValue(), new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit fetchPensionNewInboxMessages$lambda$18$lambda$17;
                                        fetchPensionNewInboxMessages$lambda$18$lambda$17 = RequiredActionsUseCase.fetchPensionNewInboxMessages$lambda$18$lambda$17(RequiredActionsUseCase.this, liveEvent4, liveEvent3);
                                        return fetchPensionNewInboxMessages$lambda$18$lambda$17;
                                    }
                                });
                            }
                        }
                        return pensionNewInboxMessages;
                    }
                    liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$1;
                    liveEvent = (LiveEvent) requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                userEntity = (UserEntity) ((Either) obj).getOrNull();
                if ((userEntity == null ? userEntity.getPlatform() : null) == PlatformEntity.GB) {
                    return null;
                }
                PensionInboxRepository pensionInboxRepository = this.pensionInboxRepository;
                requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$0 = liveEvent;
                requiredActionsUseCase$fetchPensionNewInboxMessages$1.L$1 = liveEvent2;
                requiredActionsUseCase$fetchPensionNewInboxMessages$1.label = 2;
                obj = pensionInboxRepository.getFindCheckAndTransferConversations(requiredActionsUseCase$fetchPensionNewInboxMessages$1);
                if (obj != coroutine_suspended) {
                    LiveEvent<MfViewModel.ActivityEvent> liveEvent5 = liveEvent2;
                    liveEvent3 = liveEvent;
                    liveEvent4 = liveEvent5;
                    paginateEntity = (PaginateEntity) ((Either) obj).getOrNull();
                    if (paginateEntity != null) {
                        list = items;
                        int i22 = 0;
                        if (list instanceof Collection) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                        }
                        boxInt = Boxing.boxInt(i22);
                        if (boxInt.intValue() <= 0) {
                        }
                        if (boxInt != null) {
                        }
                    }
                    return pensionNewInboxMessages;
                }
                return coroutine_suspended;
            }
        }
        requiredActionsUseCase$fetchPensionNewInboxMessages$1 = new RequiredActionsUseCase$fetchPensionNewInboxMessages$1(this, continuation);
        Object obj2 = requiredActionsUseCase$fetchPensionNewInboxMessages$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchPensionNewInboxMessages$1.label;
        Action.PensionNewInboxMessages pensionNewInboxMessages2 = null;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) obj2).getOrNull();
        if ((userEntity == null ? userEntity.getPlatform() : null) == PlatformEntity.GB) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchPensionNewInboxMessages$lambda$18$lambda$17(RequiredActionsUseCase requiredActionsUseCase, LiveEvent liveEvent, LiveEvent liveEvent2) {
        requiredActionsUseCase.trackers.trackEvent(new TrackableEvent.RequiredActionSelected(TrackableEvent.RequiredActionSelected.Action.UnreadInbox));
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToPensionInbox());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        if (r2 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPensionPendingFindCheckTransfer(LiveEvent<AppRoute.RouteTo> liveEvent, final LiveEvent<MfViewModel.ActivityEvent> liveEvent2, Continuation<? super Action> continuation) {
        RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1 requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1;
        int i;
        boolean isEnabled;
        Object user;
        UserEntity userEntity;
        LiveEvent<AppRoute.RouteTo> liveEvent3;
        final boolean z;
        final LiveEvent<AppRoute.RouteTo> liveEvent4;
        PaginateEntity paginateEntity;
        if (continuation instanceof RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1) {
            requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1 = (RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1) continuation;
            if ((requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.label -= Integer.MIN_VALUE;
                Object obj = requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    isEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2());
                    UserDataSource userDataSource = this.userDataSource;
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.Z$0 = isEnabled;
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.label = 1;
                    user = userDataSource.getUser(requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z = requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.Z$0;
                            liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$1;
                            liveEvent4 = (LiveEvent) requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            paginateEntity = (PaginateEntity) ((Either) obj).getOrNull();
                            if (read.isNotNullOrEmpty(paginateEntity == null ? paginateEntity.getItems() : null)) {
                                return new Action.PensionPendingFindCheckTransfer(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit fetchPensionPendingFindCheckTransfer$lambda$19;
                                        fetchPensionPendingFindCheckTransfer$lambda$19 = RequiredActionsUseCase.fetchPensionPendingFindCheckTransfer$lambda$19(RequiredActionsUseCase.this, z, liveEvent2, liveEvent4);
                                        return fetchPensionPendingFindCheckTransfer$lambda$19;
                                    }
                                });
                            }
                            return null;
                        }
                        z = requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.Z$0;
                        liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$1;
                        liveEvent3 = (LiveEvent) requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) obj).booleanValue()) {
                            PensionRepository pensionRepository = this.pensionRepository;
                            String str = FindCheckTransferEntity.Status.CONFIRMED.getKey() + "," + FindCheckTransferEntity.Status.PROCESSING.getKey();
                            requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$0 = liveEvent3;
                            requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$1 = liveEvent2;
                            requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.Z$0 = z;
                            requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.label = 3;
                            obj = pensionRepository.getFindCheckAndTransferRequests(str, requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1);
                            if (obj != coroutine_suspended) {
                                liveEvent4 = liveEvent3;
                                paginateEntity = (PaginateEntity) ((Either) obj).getOrNull();
                                if (read.isNotNullOrEmpty(paginateEntity == null ? paginateEntity.getItems() : null)) {
                                }
                            }
                            return coroutine_suspended;
                        }
                        return null;
                    }
                    boolean z2 = requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.Z$0;
                    liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$1;
                    LiveEvent<AppRoute.RouteTo> liveEvent5 = (LiveEvent) requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    isEnabled = z2;
                    liveEvent = liveEvent5;
                    user = obj;
                }
                userEntity = (UserEntity) ((Either) user).getOrNull();
                if ((userEntity == null ? userEntity.getPlatform() : null) == PlatformEntity.GB) {
                    UserDataSource userDataSource2 = this.userDataSource;
                    ProductEntity[] productEntityArr = {ProductEntity.SIPPDiscretionary, ProductEntity.SIPPDiscretionaryV2};
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.Z$0 = isEnabled;
                    requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.label = 2;
                    Object hasNoPortfolio = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource2, productEntityArr, requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1);
                    if (hasNoPortfolio != coroutine_suspended) {
                        liveEvent3 = liveEvent;
                        z = isEnabled;
                        obj = hasNoPortfolio;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                    return coroutine_suspended;
                }
                return null;
            }
        }
        requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1 = new RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1(this, continuation);
        Object obj2 = requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchPensionPendingFindCheckTransfer$1.label;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) user).getOrNull();
        if ((userEntity == null ? userEntity.getPlatform() : null) == PlatformEntity.GB) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchPensionPendingFindCheckTransfer$lambda$19(RequiredActionsUseCase requiredActionsUseCase, boolean z, LiveEvent liveEvent, LiveEvent liveEvent2) {
        BuildersKt__Builders_commonKt.launch$default(requiredActionsUseCase.useCaseScope, null, null, new RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$2$1(requiredActionsUseCase, z, liveEvent, liveEvent2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0059, code lost:
    
        if (r9 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPersonalDetailsUpdate(LiveEvent<AppRoute.RouteTo> liveEvent, LiveEvent<MfViewModel.ActivityEvent> liveEvent2, Continuation<? super Action> continuation) {
        RequiredActionsUseCase$fetchPersonalDetailsUpdate$1 requiredActionsUseCase$fetchPersonalDetailsUpdate$1;
        Object obj;
        int i;
        final LiveEvent<AppRoute.RouteTo> liveEvent3;
        final LiveEvent<MfViewModel.ActivityEvent> liveEvent4;
        Either either;
        Object value;
        if (continuation instanceof RequiredActionsUseCase$fetchPersonalDetailsUpdate$1) {
            requiredActionsUseCase$fetchPersonalDetailsUpdate$1 = (RequiredActionsUseCase$fetchPersonalDetailsUpdate$1) continuation;
            if ((requiredActionsUseCase$fetchPersonalDetailsUpdate$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchPersonalDetailsUpdate$1.label -= Integer.MIN_VALUE;
                obj = requiredActionsUseCase$fetchPersonalDetailsUpdate$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchPersonalDetailsUpdate$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchPersonalDetailsUpdate$1.label = 1;
                    obj = userDataSource.getUser(requiredActionsUseCase$fetchPersonalDetailsUpdate$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        liveEvent4 = (LiveEvent) requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$1;
                        liveEvent3 = (LiveEvent) requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        either = (Either) obj;
                        if (!(either instanceof Either.Left)) {
                            value = CollectionsKt.emptyList();
                        } else {
                            if (!(either instanceof Either.Right)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            value = ((Either.Right) either).getValue();
                        }
                        if (((Collection) value).isEmpty()) {
                            return new Action.PersonalDetailsUpdate(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit fetchPersonalDetailsUpdate$lambda$21;
                                    fetchPersonalDetailsUpdate$lambda$21 = RequiredActionsUseCase.fetchPersonalDetailsUpdate$lambda$21(LiveEvent.this, liveEvent3);
                                    return fetchPersonalDetailsUpdate$lambda$21;
                                }
                            });
                        }
                        return null;
                    }
                    liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$1;
                    liveEvent = (LiveEvent) requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (isNotAttached.hasAccounts((UserEntity) ((Either) obj).getOrNull())) {
                    return null;
                }
                UserDataSource userDataSource2 = this.userDataSource;
                requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$0 = liveEvent;
                requiredActionsUseCase$fetchPersonalDetailsUpdate$1.L$1 = liveEvent2;
                requiredActionsUseCase$fetchPersonalDetailsUpdate$1.label = 2;
                obj = userDataSource2.getRequiredActions(requiredActionsUseCase$fetchPersonalDetailsUpdate$1);
                if (obj != coroutine_suspended) {
                    LiveEvent<MfViewModel.ActivityEvent> liveEvent5 = liveEvent2;
                    liveEvent3 = liveEvent;
                    liveEvent4 = liveEvent5;
                    either = (Either) obj;
                    if (!(either instanceof Either.Left)) {
                    }
                    if (((Collection) value).isEmpty()) {
                    }
                }
                return coroutine_suspended;
            }
        }
        requiredActionsUseCase$fetchPersonalDetailsUpdate$1 = new RequiredActionsUseCase$fetchPersonalDetailsUpdate$1(this, continuation);
        obj = requiredActionsUseCase$fetchPersonalDetailsUpdate$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchPersonalDetailsUpdate$1.label;
        if (i != 0) {
        }
        if (isNotAttached.hasAccounts((UserEntity) ((Either) obj).getOrNull())) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchPersonalDetailsUpdate$lambda$21(LiveEvent liveEvent, LiveEvent liveEvent2) {
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToPersonalDetailsUpdate(null, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0073, code lost:
    
        if (r12 == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchVerifyBankAccount(final LiveEvent<AppRoute.RouteTo> liveEvent, LiveEvent<MfViewModel.SelectionDetailedBottomSheetUI> liveEvent2, final LiveEvent<MfViewModel.ActivityEvent> liveEvent3, Continuation<? super Action> continuation) {
        RequiredActionsUseCase$fetchVerifyBankAccount$1 requiredActionsUseCase$fetchVerifyBankAccount$1;
        int i;
        PaginateEntity paginateEntity;
        List items;
        ArrayList arrayList;
        Function0 function0;
        final LiveEvent<AppRoute.RouteTo> liveEvent4;
        final LiveEvent<MfViewModel.SelectionDetailedBottomSheetUI> liveEvent5;
        final LiveEvent<MfViewModel.ActivityEvent> liveEvent6;
        final BankAccountEntity bankAccountEntity;
        Either either;
        Object value;
        List list;
        String str;
        if (continuation instanceof RequiredActionsUseCase$fetchVerifyBankAccount$1) {
            requiredActionsUseCase$fetchVerifyBankAccount$1 = (RequiredActionsUseCase$fetchVerifyBankAccount$1) continuation;
            if ((requiredActionsUseCase$fetchVerifyBankAccount$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchVerifyBankAccount$1.label -= Integer.MIN_VALUE;
                Object obj = requiredActionsUseCase$fetchVerifyBankAccount$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchVerifyBankAccount$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PaymentRepository paymentRepository = this.paymentRepository;
                    requiredActionsUseCase$fetchVerifyBankAccount$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchVerifyBankAccount$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchVerifyBankAccount$1.L$2 = liveEvent3;
                    requiredActionsUseCase$fetchVerifyBankAccount$1.label = 1;
                    obj = paymentRepository.getBankAccounts(requiredActionsUseCase$fetchVerifyBankAccount$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = requiredActionsUseCase$fetchVerifyBankAccount$1.I$0;
                        BankAccountEntity bankAccountEntity2 = (BankAccountEntity) requiredActionsUseCase$fetchVerifyBankAccount$1.L$4;
                        LiveEvent<MfViewModel.ActivityEvent> liveEvent7 = (LiveEvent) requiredActionsUseCase$fetchVerifyBankAccount$1.L$2;
                        LiveEvent<MfViewModel.SelectionDetailedBottomSheetUI> liveEvent8 = (LiveEvent) requiredActionsUseCase$fetchVerifyBankAccount$1.L$1;
                        LiveEvent<AppRoute.RouteTo> liveEvent9 = (LiveEvent) requiredActionsUseCase$fetchVerifyBankAccount$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        bankAccountEntity = bankAccountEntity2;
                        liveEvent6 = liveEvent7;
                        liveEvent5 = liveEvent8;
                        liveEvent4 = liveEvent9;
                        either = (Either) obj;
                        if (!(either instanceof Either.Left)) {
                            value = CollectionsKt.emptyList();
                        } else {
                            if (!(either instanceof Either.Right)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            value = ((Either.Right) either).getValue();
                        }
                        list = (List) value;
                        if (list.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                List<AccountEntity.PortfolioPreview> portfolioPreviews = ((AccountEntity) it.next()).getPortfolioPreviews();
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(portfolioPreviews, 10));
                                Iterator<T> it2 = portfolioPreviews.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(((AccountEntity.PortfolioPreview) it2.next()).getId());
                                }
                                CollectionsKt.addAll(arrayList2, arrayList3);
                            }
                            str = (String) CollectionsKt.singleOrNull((List) arrayList2);
                        } else {
                            str = AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE;
                        }
                        final String str2 = str;
                        function0 = new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit fetchVerifyBankAccount$lambda$30$lambda$27;
                                fetchVerifyBankAccount$lambda$30$lambda$27 = RequiredActionsUseCase.fetchVerifyBankAccount$lambda$30$lambda$27(LiveEvent.this, liveEvent4, liveEvent6, bankAccountEntity, str2);
                                return fetchVerifyBankAccount$lambda$30$lambda$27;
                            }
                        };
                        return new Action.VerifyBankAccount(function0);
                    }
                    liveEvent3 = (LiveEvent) requiredActionsUseCase$fetchVerifyBankAccount$1.L$2;
                    liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchVerifyBankAccount$1.L$1;
                    liveEvent = (LiveEvent) requiredActionsUseCase$fetchVerifyBankAccount$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                paginateEntity = (PaginateEntity) ((Either) obj).getOrNull();
                if (paginateEntity != null && (items = paginateEntity.getItems()) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : items) {
                        if (((BankAccountEntity) obj2).getStatus() == BankAccountEntity.Status.ActionRequired) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList = arrayList4;
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        final BankAccountEntity bankAccountEntity3 = (BankAccountEntity) CollectionsKt.singleOrNull((List) arrayList);
                        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardVerifyBankAccountNudge()) || bankAccountEntity3 == null) {
                            function0 = bankAccountEntity3 != null ? new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit fetchVerifyBankAccount$lambda$30$lambda$28;
                                    fetchVerifyBankAccount$lambda$30$lambda$28 = RequiredActionsUseCase.fetchVerifyBankAccount$lambda$30$lambda$28(LiveEvent.this, liveEvent, bankAccountEntity3);
                                    return fetchVerifyBankAccount$lambda$30$lambda$28;
                                }
                            } : new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit fetchVerifyBankAccount$lambda$30$lambda$29;
                                    fetchVerifyBankAccount$lambda$30$lambda$29 = RequiredActionsUseCase.fetchVerifyBankAccount$lambda$30$lambda$29(LiveEvent.this, liveEvent);
                                    return fetchVerifyBankAccount$lambda$30$lambda$29;
                                }
                            };
                            return new Action.VerifyBankAccount(function0);
                        }
                        UserDataSource userDataSource = this.userDataSource;
                        requiredActionsUseCase$fetchVerifyBankAccount$1.L$0 = liveEvent;
                        requiredActionsUseCase$fetchVerifyBankAccount$1.L$1 = liveEvent2;
                        requiredActionsUseCase$fetchVerifyBankAccount$1.L$2 = liveEvent3;
                        requiredActionsUseCase$fetchVerifyBankAccount$1.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                        requiredActionsUseCase$fetchVerifyBankAccount$1.L$4 = bankAccountEntity3;
                        requiredActionsUseCase$fetchVerifyBankAccount$1.I$0 = 0;
                        requiredActionsUseCase$fetchVerifyBankAccount$1.label = 2;
                        Object accounts = userDataSource.getAccounts(requiredActionsUseCase$fetchVerifyBankAccount$1);
                        if (accounts != coroutine_suspended) {
                            liveEvent4 = liveEvent;
                            liveEvent5 = liveEvent2;
                            liveEvent6 = liveEvent3;
                            bankAccountEntity = bankAccountEntity3;
                            obj = accounts;
                            either = (Either) obj;
                            if (!(either instanceof Either.Left)) {
                            }
                            list = (List) value;
                            if (list.isEmpty()) {
                            }
                            final String str22 = str;
                            function0 = new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit fetchVerifyBankAccount$lambda$30$lambda$27;
                                    fetchVerifyBankAccount$lambda$30$lambda$27 = RequiredActionsUseCase.fetchVerifyBankAccount$lambda$30$lambda$27(LiveEvent.this, liveEvent4, liveEvent6, bankAccountEntity, str22);
                                    return fetchVerifyBankAccount$lambda$30$lambda$27;
                                }
                            };
                            return new Action.VerifyBankAccount(function0);
                        }
                        return coroutine_suspended;
                    }
                }
                return null;
            }
        }
        requiredActionsUseCase$fetchVerifyBankAccount$1 = new RequiredActionsUseCase$fetchVerifyBankAccount$1(this, continuation);
        Object obj3 = requiredActionsUseCase$fetchVerifyBankAccount$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchVerifyBankAccount$1.label;
        if (i != 0) {
        }
        paginateEntity = (PaginateEntity) ((Either) obj3).getOrNull();
        if (paginateEntity != null) {
            ArrayList arrayList42 = new ArrayList();
            while (r12.hasNext()) {
            }
            arrayList = arrayList42;
            if (arrayList.isEmpty()) {
            }
            if (arrayList != null) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchVerifyBankAccount$lambda$30$lambda$27(LiveEvent liveEvent, LiveEvent liveEvent2, LiveEvent liveEvent3, BankAccountEntity bankAccountEntity, String str) {
        liveEvent.postValue(BankAccountValidationOption.INSTANCE.getBottomSheetUI(liveEvent2, liveEvent3, bankAccountEntity.getId(), str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchVerifyBankAccount$lambda$30$lambda$28(LiveEvent liveEvent, LiveEvent liveEvent2, BankAccountEntity bankAccountEntity) {
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToAddBankAccountCallback("?bankAccountId=" + bankAccountEntity.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchVerifyBankAccount$lambda$30$lambda$29(LiveEvent liveEvent, LiveEvent liveEvent2) {
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToFundingDetailsSection(FundingDetailsActivity.Section.BankAccounts));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchW8BenFormEligibility(final LiveEvent<AppRoute.RouteTo> liveEvent, final LiveEvent<MfViewModel.ActivityEvent> liveEvent2, Continuation<? super Action> continuation) {
        RequiredActionsUseCase$fetchW8BenFormEligibility$1 requiredActionsUseCase$fetchW8BenFormEligibility$1;
        Object obj;
        int i;
        if (continuation instanceof RequiredActionsUseCase$fetchW8BenFormEligibility$1) {
            requiredActionsUseCase$fetchW8BenFormEligibility$1 = (RequiredActionsUseCase$fetchW8BenFormEligibility$1) continuation;
            if ((requiredActionsUseCase$fetchW8BenFormEligibility$1.label & Integer.MIN_VALUE) != 0) {
                requiredActionsUseCase$fetchW8BenFormEligibility$1.label -= Integer.MIN_VALUE;
                obj = requiredActionsUseCase$fetchW8BenFormEligibility$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requiredActionsUseCase$fetchW8BenFormEligibility$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ForeignTaxFormRepository foreignTaxFormRepository = this.foreignTaxFormRepository;
                    requiredActionsUseCase$fetchW8BenFormEligibility$1.L$0 = liveEvent;
                    requiredActionsUseCase$fetchW8BenFormEligibility$1.L$1 = liveEvent2;
                    requiredActionsUseCase$fetchW8BenFormEligibility$1.label = 1;
                    obj = foreignTaxFormRepository.userRequireSubmission(requiredActionsUseCase$fetchW8BenFormEligibility$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    liveEvent2 = (LiveEvent) requiredActionsUseCase$fetchW8BenFormEligibility$1.L$1;
                    liveEvent = (LiveEvent) requiredActionsUseCase$fetchW8BenFormEligibility$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (!((Boolean) obj).booleanValue() && FeatureProviders.INSTANCE.isEnabled(new Feature.W8BenForm())) {
                    return new Action.W8BenForm(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit fetchW8BenFormEligibility$lambda$31;
                            fetchW8BenFormEligibility$lambda$31 = RequiredActionsUseCase.fetchW8BenFormEligibility$lambda$31(LiveEvent.this, liveEvent);
                            return fetchW8BenFormEligibility$lambda$31;
                        }
                    });
                }
            }
        }
        requiredActionsUseCase$fetchW8BenFormEligibility$1 = new RequiredActionsUseCase$fetchW8BenFormEligibility$1(this, continuation);
        obj = requiredActionsUseCase$fetchW8BenFormEligibility$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requiredActionsUseCase$fetchW8BenFormEligibility$1.label;
        if (i != 0) {
        }
        return !((Boolean) obj).booleanValue() ? null : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchW8BenFormEligibility$lambda$31(LiveEvent liveEvent, LiveEvent liveEvent2) {
        liveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        liveEvent2.postValue(new AppRoute.RouteToForeignTaxForm(ForeignTaxFormActivity.ForeignTaxSource.FROM_REQUIRED_ACTION));
        return Unit.INSTANCE;
    }

    /* compiled from: RequiredActionsUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Companion;", "", "<init>", "()V", "testActions", "", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: RequiredActionsUseCase.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ActionsOrder.values().length];
                try {
                    iArr[ActionsOrder.Mfa.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ActionsOrder.PendingBankTransfer.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ActionsOrder.PensionOnHoldNoSipp.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ActionsOrder.PensionNewInboxMessages.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ActionsOrder.PensionPendingFindCheckTransfer.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ActionsOrder.PersonalDetailsUpdate.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ActionsOrder.VerifyBankAccount.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ActionsOrder.W8BenForm.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Action> testActions() {
            boolean add;
            List createListBuilder = CollectionsKt.createListBuilder();
            EnumEntries<ActionsOrder> entries = ActionsOrder.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<E> it = entries.iterator();
            while (it.hasNext()) {
                switch (WhenMappings.$EnumSwitchMapping$0[((ActionsOrder) it.next()).ordinal()]) {
                    case 1:
                        add = createListBuilder.add(new Action.Mfa(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }));
                        break;
                    case 2:
                        BigDecimal valueOf = BigDecimal.valueOf(1000);
                        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                        add = createListBuilder.addAll(CollectionsKt.listOf((Object[]) new Action.PendingBankTransfer[]{new Action.PendingBankTransfer(valueOf, new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }), new Action.PendingBankTransfer(new BigDecimal(String.valueOf(578.5d)), new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        })}));
                        break;
                    case 3:
                        add = createListBuilder.add(new Action.PensionOnHoldNoSipp(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }));
                        break;
                    case 4:
                        add = createListBuilder.addAll(CollectionsKt.listOf((Object[]) new Action.PensionNewInboxMessages[]{new Action.PensionNewInboxMessages(1, new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }), new Action.PensionNewInboxMessages(15, new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        })}));
                        break;
                    case 5:
                        add = createListBuilder.add(new Action.PensionPendingFindCheckTransfer(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }));
                        break;
                    case 6:
                        add = createListBuilder.add(new Action.PersonalDetailsUpdate(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }));
                        break;
                    case 7:
                        add = createListBuilder.add(new Action.VerifyBankAccount(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }));
                        break;
                    case 8:
                        add = createListBuilder.add(new Action.W8BenForm(new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        }));
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                arrayList.add(Boolean.valueOf(add));
            }
            createListBuilder.add(new Action.MultipleActions(3, new Function0() { // from class: com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            }));
            return CollectionsKt.build(createListBuilder);
        }
    }
}
