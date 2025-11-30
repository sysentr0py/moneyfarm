package com.moneyfarm.sections.newproductintro;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AbsProductIntroViewModel.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001CB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010%\u001a\u00020&J`\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010\u00192\b\u0010,\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010.\u001a\u00020\u00192\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0084@¢\u0006\u0002\u00103J \u00104\u001a\u00020&2\u0006\u00105\u001a\u0002062\u0006\u0010(\u001a\u00020)2\u0006\u00107\u001a\u00020\u0014H\u0007J\u0010\u00108\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0007J\u0018\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020;2\u0006\u0010(\u001a\u00020)H\u0007J\u000e\u0010<\u001a\u0004\u0018\u00010=*\u00020)H\u0007J\f\u0010>\u001a\u00020?*\u00020)H\u0007J\u0018\u0010@\u001a\u00020&2\u0006\u00105\u001a\u0002062\u0006\u0010A\u001a\u00020BH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u0018X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001d¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001f¨\u0006D"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel;", "Lcom/moneyfarm/MfViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "getNavigationFlow", "()Lcom/moneyfarm/navigation/routing/NavigationFlow;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "mLoadingFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getMLoadingFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "loadingFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "mErrorFlow", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getMErrorFlow", "errorFlow", "getErrorFlow", "resetError", "", "createPortfolioApplication", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "portfolioName", ProductIntroRoute.ProductIntroName.IS_TRANSFER, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "instrumentId", "silentFailures", "initialOrderType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "initialTargetType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;ZLcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "continueApplicationFlow", "context", "Landroid/content/Context;", "applicationId", "createPortfolio", "getPortfolioApplicationName", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "toPortfolioType", "Lcom/moneyfarm/data/enum/PortfolioType;", "toProductEntity", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ProductIntroAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsProductIntroViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AppRouter appRouter;
    private final StateFlow<MfErrorEntity> errorFlow;
    private final StateFlow<Boolean> loadingFlow;
    private final MutableStateFlow<MfErrorEntity> mErrorFlow;
    private final MutableStateFlow<Boolean> mLoadingFlow;
    private final NavigationFlow<ProductIntroRoute> navigationFlow;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    /* compiled from: AbsProductIntroViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ProductIntroType.values().length];
            try {
                iArr[ProductIntroType.GIA_XO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductIntroType.ISA_XO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductIntroType.LIFE_INSURANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductIntroType.SIPPv2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductIntroType.GIA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductIntroType.ISA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductIntroType.ISA_CASH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductIntroType.JISA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductIntroType.SIPP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductIntroType.PIP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AppRouter getAppRouter() {
        return this.appRouter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final NavigationFlow<ProductIntroRoute> getNavigationFlow() {
        return this.navigationFlow;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public AbsProductIntroViewModel(AppRouter appRouter, NavigationFlow<ProductIntroRoute> navigationFlow, UserDataSource userDataSource, Trackers trackers) {
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.appRouter = appRouter;
        this.navigationFlow = navigationFlow;
        this.userDataSource = userDataSource;
        this.trackers = trackers;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this.mLoadingFlow = MutableStateFlow;
        this.loadingFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<MfErrorEntity> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.mErrorFlow = MutableStateFlow2;
        this.errorFlow = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final String getToolbarTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16272getProductIntroCommonTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MutableStateFlow<Boolean> getMLoadingFlow() {
        return this.mLoadingFlow;
    }

    public final StateFlow<Boolean> getLoadingFlow() {
        return this.loadingFlow;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MutableStateFlow<MfErrorEntity> getMErrorFlow() {
        return this.mErrorFlow;
    }

    public final StateFlow<MfErrorEntity> getErrorFlow() {
        return this.errorFlow;
    }

    public final void resetError() {
        MutableStateFlow<MfErrorEntity> mutableStateFlow = this.mErrorFlow;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), null));
    }

    public static /* synthetic */ Object createPortfolioApplication$default(AbsProductIntroViewModel absProductIntroViewModel, ProductIntroType productIntroType, String str, Boolean bool, Boolean bool2, String str2, boolean z, PortfolioApplicationEntity.OrderType orderType, PortfolioApplicationEntity.TargetType targetType, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPortfolioApplication");
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            orderType = null;
        }
        if ((i & 128) != 0) {
            targetType = null;
        }
        return absProductIntroViewModel.createPortfolioApplication(productIntroType, str, bool, bool2, str2, z, orderType, targetType, continuation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(9:5|6|(1:(4:9|10|11|12)(2:51|52))(12:53|(1:54)|58|59|60|61|62|63|64|65|66|(1:68)(1:69))|13|14|15|(3:17|(1:18)|(2:22|(1:23)))(2:31|(3:33|(1:34)|37)(2:39|40))|27|28))|81|6|(0)(0)|13|14|15|(0)(0)|27|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0124, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createPortfolioApplication(ProductIntroType productIntroType, String str, Boolean bool, Boolean bool2, String str2, boolean z, PortfolioApplicationEntity.OrderType orderType, PortfolioApplicationEntity.TargetType targetType, Continuation<? super Unit> continuation) {
        AbsProductIntroViewModel$createPortfolioApplication$1 absProductIntroViewModel$createPortfolioApplication$1;
        int i;
        Boolean value;
        ProductIntroType productIntroType2;
        DefaultRaise defaultRaise;
        boolean z2;
        String str3;
        Raise raise;
        ProductIntroType productIntroType3;
        Either left;
        Boolean value2;
        Boolean value3;
        if (continuation instanceof AbsProductIntroViewModel$createPortfolioApplication$1) {
            absProductIntroViewModel$createPortfolioApplication$1 = (AbsProductIntroViewModel$createPortfolioApplication$1) continuation;
            if ((absProductIntroViewModel$createPortfolioApplication$1.label & Integer.MIN_VALUE) != 0) {
                absProductIntroViewModel$createPortfolioApplication$1.label -= Integer.MIN_VALUE;
                AbsProductIntroViewModel$createPortfolioApplication$1 absProductIntroViewModel$createPortfolioApplication$12 = absProductIntroViewModel$createPortfolioApplication$1;
                Object obj = absProductIntroViewModel$createPortfolioApplication$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = absProductIntroViewModel$createPortfolioApplication$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<Boolean> mutableStateFlow = this.mLoadingFlow;
                    do {
                        value = mutableStateFlow.getValue();
                        value.booleanValue();
                    } while (!mutableStateFlow.compareAndSet(value, Boxing.boxBoolean(true)));
                    DefaultRaise defaultRaise2 = new DefaultRaise(false);
                    try {
                        try {
                            DefaultRaise defaultRaise3 = defaultRaise2;
                            UserDataSource userDataSource = this.userDataSource;
                            ProductEntity productEntity = toProductEntity(productIntroType);
                            productIntroType2 = productIntroType;
                            try {
                                absProductIntroViewModel$createPortfolioApplication$12.L$0 = productIntroType2;
                                absProductIntroViewModel$createPortfolioApplication$12.L$1 = str;
                                absProductIntroViewModel$createPortfolioApplication$12.L$2 = SpillingKt.nullOutSpilledVariable(bool);
                                absProductIntroViewModel$createPortfolioApplication$12.L$3 = SpillingKt.nullOutSpilledVariable(bool2);
                                absProductIntroViewModel$createPortfolioApplication$12.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                                absProductIntroViewModel$createPortfolioApplication$12.L$5 = SpillingKt.nullOutSpilledVariable(orderType);
                                absProductIntroViewModel$createPortfolioApplication$12.L$6 = SpillingKt.nullOutSpilledVariable(targetType);
                                absProductIntroViewModel$createPortfolioApplication$12.L$7 = defaultRaise2;
                                absProductIntroViewModel$createPortfolioApplication$12.L$8 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                                absProductIntroViewModel$createPortfolioApplication$12.L$9 = defaultRaise3;
                                z2 = z;
                                try {
                                    absProductIntroViewModel$createPortfolioApplication$12.Z$0 = z2;
                                    absProductIntroViewModel$createPortfolioApplication$12.I$0 = 0;
                                    absProductIntroViewModel$createPortfolioApplication$12.I$1 = 0;
                                    absProductIntroViewModel$createPortfolioApplication$12.I$2 = 0;
                                    absProductIntroViewModel$createPortfolioApplication$12.I$3 = 0;
                                    absProductIntroViewModel$createPortfolioApplication$12.label = 1;
                                    Object postPortfolioApplications = userDataSource.postPortfolioApplications(str, productEntity, bool, bool2, str2, orderType, targetType, absProductIntroViewModel$createPortfolioApplication$12);
                                    if (postPortfolioApplications == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    raise = defaultRaise3;
                                    obj = postPortfolioApplications;
                                    str3 = str;
                                    defaultRaise = defaultRaise2;
                                    productIntroType3 = productIntroType2;
                                } catch (RaiseCancellationException e) {
                                    e = e;
                                    str3 = str;
                                    defaultRaise = defaultRaise2;
                                    defaultRaise.complete();
                                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                    productIntroType3 = productIntroType2;
                                    if (!(left instanceof Either.Left)) {
                                    }
                                    return Unit.INSTANCE;
                                }
                            } catch (RaiseCancellationException e2) {
                                e = e2;
                                z2 = z;
                                str3 = str;
                                defaultRaise = defaultRaise2;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                productIntroType3 = productIntroType2;
                                if (!(left instanceof Either.Left)) {
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise2;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        productIntroType2 = productIntroType;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = absProductIntroViewModel$createPortfolioApplication$12.I$3;
                    int i3 = absProductIntroViewModel$createPortfolioApplication$12.I$2;
                    int i4 = absProductIntroViewModel$createPortfolioApplication$12.I$1;
                    int i5 = absProductIntroViewModel$createPortfolioApplication$12.I$0;
                    boolean z3 = absProductIntroViewModel$createPortfolioApplication$12.Z$0;
                    raise = (Raise) absProductIntroViewModel$createPortfolioApplication$12.L$9;
                    defaultRaise = (DefaultRaise) absProductIntroViewModel$createPortfolioApplication$12.L$7;
                    str3 = (String) absProductIntroViewModel$createPortfolioApplication$12.L$1;
                    productIntroType3 = (ProductIntroType) absProductIntroViewModel$createPortfolioApplication$12.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj);
                            z2 = z3;
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e4) {
                        e = e4;
                        z2 = z3;
                        productIntroType2 = productIntroType3;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        productIntroType3 = productIntroType2;
                        if (!(left instanceof Either.Left)) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                Object bind = raise.bind((Either<? extends Error, ? extends Object>) obj);
                ProductEntity productEntity2 = toProductEntity(productIntroType3);
                this.trackers.trackEvent(new TrackableEvent.PortfolioApplicationCreated(productEntity2));
                this.trackers.trackEvent(new TrackableEvent.PortfolioApplicationStarted(productEntity2));
                defaultRaise.complete();
                left = new Either.Right((PortfolioApplicationEntity) bind);
                if (!(left instanceof Either.Left)) {
                    MutableStateFlow<Boolean> mutableStateFlow2 = this.mLoadingFlow;
                    do {
                        value3 = mutableStateFlow2.getValue();
                        value3.booleanValue();
                    } while (!mutableStateFlow2.compareAndSet(value3, Boxing.boxBoolean(false)));
                    if (!z2) {
                        MutableStateFlow<MfErrorEntity> mutableStateFlow3 = this.mErrorFlow;
                        do {
                        } while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), (MfErrorEntity) ((Either.Left) left).getValue()));
                    }
                } else {
                    if (!(left instanceof Either.Right)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MutableStateFlow<Boolean> mutableStateFlow4 = this.mLoadingFlow;
                    do {
                        value2 = mutableStateFlow4.getValue();
                        value2.booleanValue();
                    } while (!mutableStateFlow4.compareAndSet(value2, Boxing.boxBoolean(false)));
                    Either.Right right = (Either.Right) left;
                    this.navigationFlow.goToRoute(new ProductIntroRoute.ProductIntroConfirmation(productIntroType3, PortfolioApplicationUtils.INSTANCE.getApplicationRow((PortfolioApplicationEntity) right.getValue(), CollectionsKt.emptyList(), new Function1() { // from class: com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit createPortfolioApplication$lambda$11$lambda$8;
                            createPortfolioApplication$lambda$11$lambda$8 = AbsProductIntroViewModel.createPortfolioApplication$lambda$11$lambda$8(((Boolean) obj2).booleanValue());
                            return createPortfolioApplication$lambda$11$lambda$8;
                        }
                    }, ViewHolderState.LOADING, new ProductIntroAction.ApplicationPrimary(productIntroType3, ((PortfolioApplicationEntity) right.getValue()).getApplicationId()), null, null, null), str3), new Function1() { // from class: com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit createPortfolioApplication$lambda$11$lambda$10;
                            createPortfolioApplication$lambda$11$lambda$10 = AbsProductIntroViewModel.createPortfolioApplication$lambda$11$lambda$10((NavOptionsBuilder) obj2);
                            return createPortfolioApplication$lambda$11$lambda$10;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        absProductIntroViewModel$createPortfolioApplication$1 = new AbsProductIntroViewModel$createPortfolioApplication$1(this, continuation);
        AbsProductIntroViewModel$createPortfolioApplication$1 absProductIntroViewModel$createPortfolioApplication$122 = absProductIntroViewModel$createPortfolioApplication$1;
        Object obj2 = absProductIntroViewModel$createPortfolioApplication$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = absProductIntroViewModel$createPortfolioApplication$122.label;
        if (i != 0) {
        }
        Object bind2 = raise.bind((Either<? extends Error, ? extends Object>) obj2);
        ProductEntity productEntity22 = toProductEntity(productIntroType3);
        this.trackers.trackEvent(new TrackableEvent.PortfolioApplicationCreated(productEntity22));
        this.trackers.trackEvent(new TrackableEvent.PortfolioApplicationStarted(productEntity22));
        defaultRaise.complete();
        left = new Either.Right((PortfolioApplicationEntity) bind2);
        if (!(left instanceof Either.Left)) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createPortfolioApplication$lambda$11$lambda$8(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createPortfolioApplication$lambda$11$lambda$10(NavOptionsBuilder goToRoute) {
        Intrinsics.checkNotNullParameter(goToRoute, "$this$goToRoute");
        goToRoute.popUpTo(R.id.product_intro_detail, new Function1() { // from class: com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit createPortfolioApplication$lambda$11$lambda$10$lambda$9;
                createPortfolioApplication$lambda$11$lambda$10$lambda$9 = AbsProductIntroViewModel.createPortfolioApplication$lambda$11$lambda$10$lambda$9((PopUpToBuilder) obj);
                return createPortfolioApplication$lambda$11$lambda$10$lambda$9;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createPortfolioApplication$lambda$11$lambda$10$lambda$9(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    public final void continueApplicationFlow(Context context, ProductIntroType productIntroType, String applicationId) {
        AppRoute.RouteToWizardShareInvesting routeToWizardShareInvesting;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        int i = WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()];
        if (i == 1 || i == 2) {
            routeToWizardShareInvesting = new AppRoute.RouteToWizardShareInvesting("?applicationId=" + applicationId);
        } else if (i == 3) {
            routeToWizardShareInvesting = new AppRoute.RouteToOnBoardingCallback("?applicationId=" + applicationId);
        } else if (i == 4) {
            this.trackers.trackEvent(new TrackableEvent.InsuranceApplicationSelected());
            routeToWizardShareInvesting = new AppRoute.RouteToLifeInsurancePortfolioApplication(applicationId);
        } else if (i == 5) {
            routeToWizardShareInvesting = new AppRoute.RouteToCreateSipp("?applicationId=" + applicationId);
        } else {
            routeToWizardShareInvesting = new AppRoute.RouteToOnBoardingCallback("?applicationId=" + applicationId);
        }
        AppRouter.navigateTo$default(this.appRouter, context, routeToWizardShareInvesting, false, 4, null);
        getMActivityEventLiveEvent().postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
    }

    public final void createPortfolio(ProductIntroType productIntroType) {
        Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
        NavigationFlow.goToRoute$default(this.navigationFlow, new ProductIntroRoute.ProductIntroName(productIntroType, null, null, null, null), null, 2, null);
    }

    private static final Void getPortfolioApplicationName$throwException(ProductIntroType productIntroType, UserEntity userEntity) {
        throw new IllegalArgumentException("ProductIntro type: " + productIntroType + " is not allowed for platform " + userEntity.getPlatform());
    }

    public final String getPortfolioApplicationName(UserEntity user, ProductIntroType productIntroType) {
        String m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$1[user.getPlatform().ordinal()];
        if (i == 1) {
            switch (WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()]) {
                case 1:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU();
                    break;
                case 2:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16633getProductIntroIsaExecutionOnlyApplicationDefaultNameJxLJQgU();
                    break;
                case 3:
                case 4:
                case 11:
                    getPortfolioApplicationName$throwException(productIntroType, user);
                    throw new KotlinNothingValueException();
                case 5:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16684getProductIntroSippApplicationDefaultNameJxLJQgU();
                    break;
                case 6:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16572getProductIntroGiaApplicationDefaultNameJxLJQgU();
                    break;
                case 7:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16621getProductIntroIsaApplicationDefaultNameJxLJQgU();
                    break;
                case 8:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16622getProductIntroIsaCashApplicationDefaultNameJxLJQgU();
                    break;
                case 9:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16652getProductIntroJisaApplicationDefaultNameJxLJQgU();
                    break;
                case 10:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16684getProductIntroSippApplicationDefaultNameJxLJQgU();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            switch (WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()]) {
                case 1:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU();
                    break;
                case 2:
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    getPortfolioApplicationName$throwException(productIntroType, user);
                    throw new KotlinNothingValueException();
                case 3:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16561xd1a54e47();
                    break;
                case 4:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16653getProductIntroLifeInsuranceApplicationDefaultNameJxLJQgU();
                    break;
                case 6:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16572getProductIntroGiaApplicationDefaultNameJxLJQgU();
                    break;
                case 11:
                    m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU = MfSSmithersKey.INSTANCE.m16665getProductIntroPipApplicationDefaultNameJxLJQgU();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return companion.m12700smithersCeaDx_A(m16573getProductIntroGiaExecutionOnlyApplicationDefaultNameJxLJQgU, new MfSParam[0]);
    }

    public final PortfolioType toPortfolioType(ProductIntroType productIntroType) {
        Intrinsics.checkNotNullParameter(productIntroType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return null;
            case 4:
            case 5:
            default:
                throw new IllegalArgumentException("Product intro type cannot be converted into a PortfolioType");
            case 6:
                return PortfolioType.GIA;
            case 7:
                return PortfolioType.ISA;
            case 8:
                return null;
            case 9:
                return PortfolioType.JISA;
            case 10:
                return PortfolioType.SIPP;
            case 11:
                return PortfolioType.PIP;
        }
    }

    public final ProductEntity toProductEntity(ProductIntroType productIntroType) {
        Intrinsics.checkNotNullParameter(productIntroType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()]) {
            case 1:
                return ProductEntity.GiaExecutionOnly;
            case 2:
                return ProductEntity.IsaExecutionOnly;
            case 3:
                return ProductEntity.GiaAdviceAndExecution;
            case 4:
                return ProductEntity.LifeInsuranceDiscretionary;
            case 5:
                return ProductEntity.SIPPDiscretionaryV2;
            case 6:
                return ProductEntity.GiaDiscretionary;
            case 7:
                return ProductEntity.IsaDiscretionary;
            case 8:
                return ProductEntity.IsaCash;
            case 9:
                return ProductEntity.JisaDiscretionary;
            case 10:
                return ProductEntity.SIPPDiscretionary;
            case 11:
                return ProductEntity.PipDiscretionary;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public void onAction(Context context, UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof ProductIntroAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(((ProductIntroAction) action) instanceof ProductIntroAction.ApplicationPrimary)) {
            throw new NoWhenBranchMatchedException();
        }
        ProductIntroAction.ApplicationPrimary applicationPrimary = (ProductIntroAction.ApplicationPrimary) action;
        ProductIntroType product = applicationPrimary.getProduct();
        String applicationId = applicationPrimary.getApplicationId();
        if (applicationId == null) {
            applicationId = "";
        }
        continueApplicationFlow(context, product, applicationId);
    }

    /* compiled from: AbsProductIntroViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel$ProductIntroAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ApplicationPrimary", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel$ProductIntroAction$ApplicationPrimary;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ProductIntroAction extends UiModelCta.Action {

        /* compiled from: AbsProductIntroViewModel.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel$ProductIntroAction$ApplicationPrimary;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel$ProductIntroAction;", "product", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "applicationId", "", "<init>", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Ljava/lang/String;)V", "getProduct", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getApplicationId", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ApplicationPrimary implements ProductIntroAction {
            public static final int $stable = 0;
            public static final Parcelable.Creator<ApplicationPrimary> CREATOR = new Creator();
            private final String applicationId;
            private final ProductIntroType product;

            /* compiled from: AbsProductIntroViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<ApplicationPrimary> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ApplicationPrimary createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new ApplicationPrimary(ProductIntroType.valueOf(parcel.readString()), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ApplicationPrimary[] newArray(int i) {
                    return new ApplicationPrimary[i];
                }
            }

            public static /* synthetic */ ApplicationPrimary copy$default(ApplicationPrimary applicationPrimary, ProductIntroType productIntroType, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    productIntroType = applicationPrimary.product;
                }
                if ((i & 2) != 0) {
                    str = applicationPrimary.applicationId;
                }
                return applicationPrimary.copy(productIntroType, str);
            }

            /* renamed from: component1, reason: from getter */
            public final ProductIntroType getProduct() {
                return this.product;
            }

            /* renamed from: component2, reason: from getter */
            public final String getApplicationId() {
                return this.applicationId;
            }

            public final ApplicationPrimary copy(ProductIntroType product, String applicationId) {
                Intrinsics.checkNotNullParameter(product, "product");
                return new ApplicationPrimary(product, applicationId);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ApplicationPrimary)) {
                    return false;
                }
                ApplicationPrimary applicationPrimary = (ApplicationPrimary) other;
                return this.product == applicationPrimary.product && Intrinsics.areEqual(this.applicationId, applicationPrimary.applicationId);
            }

            public int hashCode() {
                int hashCode = this.product.hashCode() * 31;
                String str = this.applicationId;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "ApplicationPrimary(product=" + this.product + ", applicationId=" + this.applicationId + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.product.name());
                dest.writeString(this.applicationId);
            }

            public ApplicationPrimary(ProductIntroType product, String str) {
                Intrinsics.checkNotNullParameter(product, "product");
                this.product = product;
                this.applicationId = str;
            }

            public final String getApplicationId() {
                return this.applicationId;
            }

            public final ProductIntroType getProduct() {
                return this.product;
            }
        }
    }
}
