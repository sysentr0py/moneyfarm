package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.packages.PackageEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PackagesRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$fetchPackages$1", f = "VMPortfolioRecommendationPreview.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2}, l = {863, 864, 898}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u247", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-VMPortfolioRecommendationPreview$fetchPackages$1$state$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u247", "customerPackage", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-VMPortfolioRecommendationPreview$fetchPackages$1$state$1", "state"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$fetchPackages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$fetchPackages$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Continuation<? super VMPortfolioRecommendationPreview$fetchPackages$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioRecommendationPreview$fetchPackages$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$fetchPackages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x020a, code lost:
    
        if (r4.emit(r0, r16) == r2) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0195 A[Catch: all -> 0x01b7, RaiseCancellationException -> 0x01c1, TryCatch #6 {RaiseCancellationException -> 0x01c1, all -> 0x01b7, blocks: (B:16:0x00e2, B:18:0x00ec, B:20:0x00fb, B:21:0x0101, B:23:0x0107, B:27:0x0116, B:29:0x011a, B:31:0x0195, B:32:0x01ac, B:58:0x012f, B:59:0x0135, B:61:0x013b, B:63:0x014e, B:64:0x0157, B:68:0x017b, B:70:0x017f, B:81:0x00a7, B:84:0x00bd, B:96:0x0080), top: B:95:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012f A[Catch: all -> 0x01b7, RaiseCancellationException -> 0x01c1, TryCatch #6 {RaiseCancellationException -> 0x01c1, all -> 0x01b7, blocks: (B:16:0x00e2, B:18:0x00ec, B:20:0x00fb, B:21:0x0101, B:23:0x0107, B:27:0x0116, B:29:0x011a, B:31:0x0195, B:32:0x01ac, B:58:0x012f, B:59:0x0135, B:61:0x013b, B:63:0x014e, B:64:0x0157, B:68:0x017b, B:70:0x017f, B:81:0x00a7, B:84:0x00bd, B:96:0x0080), top: B:95:0x0080 }] */
    /* JADX WARN: Type inference failed for: r10v7, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r11v3, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        Object user;
        final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview;
        int i;
        int i2;
        int i3;
        int i4;
        DefaultRaise defaultRaise3;
        PackageType customerPackage;
        Object packages;
        Raise raise;
        DefaultRaise defaultRaise4;
        Throwable th;
        RaiseCancellationException e;
        Either left;
        VMPortfolioRecommendationPreview.PackagesUiState packagesUiState;
        MutableStateFlow mutableStateFlow;
        List list;
        Object obj2;
        Pair pair;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview2 = this.this$0;
            defaultRaise = new DefaultRaise(false);
            try {
                defaultRaise2 = defaultRaise;
                UserDataSource userDataSource = vMPortfolioRecommendationPreview2.getUserDataSource();
                this.L$0 = vMPortfolioRecommendationPreview2;
                this.L$1 = defaultRaise;
                this.L$2 = defaultRaise2;
                this.L$3 = defaultRaise2;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                user = userDataSource.getUser(this);
            } catch (RaiseCancellationException e2) {
                e = e2;
                defaultRaise4 = defaultRaise;
                defaultRaise4.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                if (!(left instanceof Either.Right)) {
                }
                mutableStateFlow = this.this$0._packagesUiStateFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            } catch (Throwable th2) {
                th = th2;
                defaultRaise4 = defaultRaise;
                defaultRaise4.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            if (user == coroutine_suspended) {
                return coroutine_suspended;
            }
            vMPortfolioRecommendationPreview = vMPortfolioRecommendationPreview2;
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            defaultRaise3 = defaultRaise2;
        } else if (i5 == 1) {
            i = this.I$3;
            int i6 = this.I$2;
            int i7 = this.I$1;
            int i8 = this.I$0;
            ?? r10 = (Raise) this.L$3;
            ?? r11 = (Raise) this.L$2;
            DefaultRaise defaultRaise5 = (DefaultRaise) this.L$1;
            vMPortfolioRecommendationPreview = (VMPortfolioRecommendationPreview) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                defaultRaise3 = r10;
                defaultRaise2 = r11;
                i3 = i7;
                defaultRaise = defaultRaise5;
                i4 = i8;
                i2 = i6;
                user = obj;
            } catch (RaiseCancellationException e3) {
                e = e3;
                defaultRaise4 = defaultRaise5;
                defaultRaise4.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                if (!(left instanceof Either.Right)) {
                }
                mutableStateFlow = this.this$0._packagesUiStateFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            } catch (Throwable th3) {
                th = th3;
                defaultRaise4 = defaultRaise5;
                defaultRaise4.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            PackageType packageType = (PackageType) this.L$4;
            raise = (Raise) this.L$3;
            defaultRaise4 = (DefaultRaise) this.L$1;
            VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview3 = (VMPortfolioRecommendationPreview) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                vMPortfolioRecommendationPreview = vMPortfolioRecommendationPreview3;
                defaultRaise = defaultRaise4;
                customerPackage = packageType;
                packages = obj;
                list = (List) raise.bind((Either) packages);
            } catch (RaiseCancellationException e4) {
                e = e4;
                defaultRaise4.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                if (!(left instanceof Either.Right)) {
                }
                mutableStateFlow = this.this$0._packagesUiStateFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            } catch (Throwable th4) {
                th = th4;
                defaultRaise4.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            if (customerPackage != null || !FeatureProviders.INSTANCE.isEnabled(new Feature.Pricing2025ActivePackage())) {
                if (customerPackage == null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        PackageEntity packageEntity = (PackageEntity) obj2;
                        BigDecimal fromAmount = packageEntity.getFromAmount();
                        BigDecimal toAmount = packageEntity.getToAmount();
                        if (toAmount == null) {
                            toAmount = BigDecimal.valueOf(Double.MAX_VALUE);
                        }
                        Intrinsics.checkNotNull(toAmount);
                        ClosedRange rangeTo = RangesKt.rangeTo(fromAmount, toAmount);
                        BigDecimal add = vMPortfolioRecommendationPreview.getInitialAmount().add(vMPortfolioRecommendationPreview.getMonthlyContribution());
                        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
                        if (rangeTo.contains(add)) {
                            break;
                        }
                    }
                    PackageEntity packageEntity2 = (PackageEntity) obj2;
                    if (packageEntity2 != null) {
                        pair = TuplesKt.to(packageEntity2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17951getWizardComponentPortfolioPreviewTierEstimatedTitleJxLJQgU(), new MfSParam[0]));
                        VMPortfolioRecommendationPreview.PackagesUiState uiState = pair != null ? vMPortfolioRecommendationPreview.toUiState((PackageEntity) pair.component1(), (String) pair.component2(), new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$fetchPackages$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$7$lambda$6$lambda$5;
                                invokeSuspend$lambda$7$lambda$6$lambda$5 = VMPortfolioRecommendationPreview$fetchPackages$1.invokeSuspend$lambda$7$lambda$6$lambda$5(VMPortfolioRecommendationPreview.this);
                                return invokeSuspend$lambda$7$lambda$6$lambda$5;
                            }
                        }) : null;
                        defaultRaise.complete();
                        left = new Either.Right(uiState);
                        if (!(left instanceof Either.Right)) {
                            packagesUiState = (VMPortfolioRecommendationPreview.PackagesUiState) ((Either.Right) left).getValue();
                        } else {
                            if (!(left instanceof Either.Left)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            packagesUiState = null;
                        }
                        mutableStateFlow = this.this$0._packagesUiStateFlow;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                    }
                }
                pair = null;
                if (pair != null) {
                }
                defaultRaise.complete();
                left = new Either.Right(uiState);
                if (!(left instanceof Either.Right)) {
                }
                mutableStateFlow = this.this$0._packagesUiStateFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            } else {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    obj3 = it2.next();
                    if (((PackageEntity) obj3).getType() == customerPackage) {
                        break;
                    }
                }
                PackageEntity packageEntity3 = (PackageEntity) obj3;
                if (packageEntity3 != null) {
                    pair = TuplesKt.to(packageEntity3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17950getWizardComponentPortfolioPreviewTierCurrentTitleJxLJQgU(), new MfSParam[0]));
                    if (pair != null) {
                    }
                    defaultRaise.complete();
                    left = new Either.Right(uiState);
                    if (!(left instanceof Either.Right)) {
                    }
                    mutableStateFlow = this.this$0._packagesUiStateFlow;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                }
                pair = null;
                if (pair != null) {
                }
                defaultRaise.complete();
                left = new Either.Right(uiState);
                if (!(left instanceof Either.Right)) {
                }
                mutableStateFlow = this.this$0._packagesUiStateFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            }
        }
        customerPackage = ((UserEntity) defaultRaise3.bind((Either) user)).getCustomerPackage().getCustomerPackage();
        if (customerPackage == PackageType.Undefined) {
            customerPackage = null;
        }
        PackagesRepository packagesRepository = vMPortfolioRecommendationPreview.getPackagesRepository();
        this.L$0 = vMPortfolioRecommendationPreview;
        this.L$1 = defaultRaise;
        this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
        this.L$3 = defaultRaise2;
        this.L$4 = customerPackage;
        this.I$0 = i4;
        this.I$1 = i3;
        this.I$2 = i2;
        this.I$3 = i;
        this.label = 2;
        packages = packagesRepository.getPackages(this);
        if (packages == coroutine_suspended) {
            return coroutine_suspended;
        }
        raise = defaultRaise2;
        list = (List) raise.bind((Either) packages);
        if (customerPackage != null) {
        }
        if (customerPackage == null) {
        }
        pair = null;
        if (pair != null) {
        }
        defaultRaise.complete();
        left = new Either.Right(uiState);
        if (!(left instanceof Either.Right)) {
        }
        mutableStateFlow = this.this$0._packagesUiStateFlow;
        this.L$0 = SpillingKt.nullOutSpilledVariable(packagesUiState);
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$7$lambda$6$lambda$5(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview) {
        Channel channel;
        channel = vMPortfolioRecommendationPreview.appRouterNavigationChannel;
        channel.mo9388trySendJP2dKIU(new AppRoute.RouteToPackages());
        return Unit.INSTANCE;
    }
}
