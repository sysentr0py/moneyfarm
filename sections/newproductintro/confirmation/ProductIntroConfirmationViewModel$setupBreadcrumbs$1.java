package com.moneyfarm.sections.newproductintro.confirmation;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroConfirmationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1", f = "ProductIntroConfirmationViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {135, 163, 165, 183}, m = "invokeSuspend", n = {"$this$update$iv", "prevValue$iv", "currentState", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "applicationId", "wizardType", "$i$f$update", "$i$a$-update-ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2", "$this$update$iv", "prevValue$iv", "currentState", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "applicationId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u248_u24lambda_u244", g.h, "$i$f$update", "$i$a$-update-ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$result$1", "$i$a$-let-ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$result$1$lifeInsuranceStatus$1", "$this$update$iv", "prevValue$iv", "currentState", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "applicationId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u248_u24lambda_u244", "lifeInsuranceStatus", "$i$f$update", "$i$a$-update-ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$result$1", "$this$update$iv", "prevValue$iv", "currentState", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "applicationId", "$i$f$update", "$i$a$-update-ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2"}, s = {"L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class ProductIntroConfirmationViewModel$setupBreadcrumbs$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ProductIntroConfirmationViewModel this$0;

    /* compiled from: ProductIntroConfirmationViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.GiaExecutionOnly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.IsaExecutionOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroConfirmationViewModel$setupBreadcrumbs$1(ProductIntroConfirmationViewModel productIntroConfirmationViewModel, Context context, Continuation<? super ProductIntroConfirmationViewModel$setupBreadcrumbs$1> continuation) {
        super(2, continuation);
        this.this$0 = productIntroConfirmationViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductIntroConfirmationViewModel$setupBreadcrumbs$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductIntroConfirmationViewModel$setupBreadcrumbs$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:91|(1:40)|41|42|43|44|45|46|47|48|49|50|51|52|(1:66)(11:54|55|56|57|(1:59)(1:62)|60|61|13|(0)(0)|16|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:91|40|41|42|43|44|45|46|47|48|49|50|51|52|(1:66)(11:54|55|56|57|(1:59)(1:62)|60|61|13|(0)(0)|16|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:80)|81|82|83|84|(5:86|87|88|89|(15:91|40|41|42|43|44|45|46|47|48|49|50|51|52|(1:66)(11:54|55|56|57|(1:59)(1:62)|60|61|13|(0)(0)|16|(0)(0)))(12:92|43|44|45|46|47|48|49|50|51|52|(0)(0)))) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x029b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x029f, code lost:
    
        r6 = r2;
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x035c, code lost:
    
        r13 = r11;
        r11 = r9;
        r9 = r3;
        r3 = r14;
        r14 = r12;
        r12 = r10;
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01d3, code lost:
    
        if (r0 == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0334, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0335, code lost:
    
        r6 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0340, code lost:
    
        r15 = r5;
        r12 = r14;
        r14 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0338, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x033d, code lost:
    
        r6 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x033a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x033b, code lost:
    
        r5 = r20;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x01d3 -> B:8:0x01d8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        ProductIntroConfirmationViewModel.ProductConfirmationData productConfirmationData;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        final ProductIntroConfirmationViewModel productIntroConfirmationViewModel;
        final Context context;
        int i;
        MutableStateFlow mutableStateFlow4;
        String str;
        final ProductIntroConfirmationViewModel productIntroConfirmationViewModel2;
        Wizard.Type type;
        final Context context2;
        UiModelCta uiModelCta;
        Object obj2;
        Object obj3;
        PortfolioApplicationRow portfolioApplicationRow;
        ProductIntroConfirmationViewModel.ProductConfirmationData productConfirmationData2;
        Object obj4;
        int i2;
        ApiResult apiResult;
        Context context3;
        ProductIntroConfirmationViewModel productIntroConfirmationViewModel3;
        List<PortfolioApplicationRow.Breadcrumb> emptyList;
        ViewHolderState viewHolderState;
        List<PortfolioApplicationRow.Breadcrumb> list;
        ProductIntroConfirmationViewModel.ProductConfirmationData productConfirmationData3;
        PortfolioApplicationRow portfolioApplicationRow2;
        Object obj5;
        ViewHolderState viewHolderState2;
        ProductIntroConfirmationViewModel productIntroConfirmationViewModel4;
        Context context4;
        Object obj6;
        ProductIntroConfirmationViewModel.ProductConfirmationData productConfirmationData4;
        PortfolioApplicationRow portfolioApplicationRow3;
        DefaultRaise defaultRaise;
        int i3;
        MutableStateFlow mutableStateFlow5;
        RaiseCancellationException e;
        Throwable th;
        ProductIntroConfirmationViewModel productIntroConfirmationViewModel5;
        Context context5;
        Raise raise;
        Object obj7;
        ProductIntroConfirmationViewModel.ProductConfirmationData productConfirmationData5;
        int i4;
        PortfolioApplicationRow portfolioApplicationRow4;
        int i5;
        int i6;
        String str2;
        Object obj8;
        int i7;
        Raise raise2;
        int i8;
        LifeInsuranceEntity.Status status;
        int i9;
        int i10;
        DefaultRaise defaultRaise2;
        int i11;
        Either.Left left;
        List<PortfolioApplicationRow.Breadcrumb> list2;
        ViewHolderState viewHolderState3;
        Object obj9;
        LifeInsuranceApplicationBreadcrumbsUseCase lifeInsuranceApplicationBreadcrumbsUseCase;
        PortfolioApplicationRow application;
        String portfolioApplicationId;
        int i12;
        Datamanager datamanager;
        LifeInsuranceRepository lifeInsuranceRepository;
        UserDataSource userDataSource;
        ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4;
        UiModelCta primaryCta;
        List<PortfolioApplicationRow.Breadcrumb> emptyList2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = this.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._productConfirmationFlow;
            do {
                value = mutableStateFlow.getValue();
                productConfirmationData = (ProductIntroConfirmationViewModel.ProductConfirmationData) value;
            } while (!mutableStateFlow.compareAndSet(value, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData, PortfolioApplicationRow.copy$default(productConfirmationData.getApplication(), null, null, null, null, null, null, null, null, null, null, null, null, ViewHolderState.LOADING, null, null, null, false, null, false, 520191, null), null, null, null, null, 30, null)));
            mutableStateFlow2 = this.this$0._productConfirmationFlow;
            mutableStateFlow3 = mutableStateFlow2;
            productIntroConfirmationViewModel = this.this$0;
            context = this.$context;
            i = 0;
            obj5 = mutableStateFlow3.getValue();
            productConfirmationData3 = (ProductIntroConfirmationViewModel.ProductConfirmationData) obj5;
            application = productConfirmationData3.getApplication();
            portfolioApplicationId = application.getPortfolioApplicationId();
            if (portfolioApplicationId == null) {
            }
            str2 = portfolioApplicationId;
            i12 = WhenMappings.$EnumSwitchMapping$0[application.getProduct().ordinal()];
            if (i12 == 1) {
            }
            obj3 = coroutine_suspended;
            Wizard.Type type2 = Wizard.Type.ShareInvesting;
            datamanager = productIntroConfirmationViewModel.dataManager;
            Map<String, String> mapOf = MapsKt.mapOf(TuplesKt.to("applicationId", str2));
            this.L$0 = mutableStateFlow3;
            this.L$1 = productIntroConfirmationViewModel;
            this.L$2 = context;
            this.L$3 = obj5;
            this.L$4 = productConfirmationData3;
            this.L$5 = application;
            this.L$6 = str2;
            this.L$7 = type2;
            uiModelCta = null;
            this.L$8 = null;
            this.L$9 = null;
            this.L$10 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 1;
            obj4 = datamanager.getWizardFlows(null, type2, mapOf, this);
            if (obj4 != obj3) {
            }
        } else if (i13 == 1) {
            i2 = this.I$0;
            Wizard.Type type3 = (Wizard.Type) this.L$7;
            String str3 = (String) this.L$6;
            portfolioApplicationRow = (PortfolioApplicationRow) this.L$5;
            ProductIntroConfirmationViewModel.ProductConfirmationData productConfirmationData6 = (ProductIntroConfirmationViewModel.ProductConfirmationData) this.L$4;
            obj2 = this.L$3;
            Context context6 = (Context) this.L$2;
            ProductIntroConfirmationViewModel productIntroConfirmationViewModel6 = (ProductIntroConfirmationViewModel) this.L$1;
            MutableStateFlow mutableStateFlow6 = (MutableStateFlow) this.L$0;
            ResultKt.throwOnFailure(obj);
            str = str3;
            productIntroConfirmationViewModel2 = productIntroConfirmationViewModel6;
            mutableStateFlow4 = mutableStateFlow6;
            type = type3;
            productConfirmationData2 = productConfirmationData6;
            context2 = context6;
            uiModelCta = null;
            obj3 = coroutine_suspended;
            obj4 = obj;
            apiResult = (ApiResult) obj4;
            if (!(apiResult instanceof ApiResult.Success)) {
            }
            list = emptyList;
            productConfirmationData3 = productConfirmationData2;
            portfolioApplicationRow2 = portfolioApplicationRow;
            obj5 = obj2;
            viewHolderState2 = viewHolderState;
            mutableStateFlow3 = mutableStateFlow4;
            productIntroConfirmationViewModel = productIntroConfirmationViewModel3;
            context = context3;
            i = i2;
            productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
            primaryCta = portfolioApplicationRow2.getPrimaryCta();
            if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$8$lambda$7;
                    invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                    return invokeSuspend$lambda$8$lambda$7;
                }
            }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
            }
        } else if (i13 == 2) {
            int i14 = this.I$5;
            int i15 = this.I$4;
            int i16 = this.I$3;
            int i17 = this.I$2;
            int i18 = this.I$1;
            int i19 = this.I$0;
            Raise raise3 = (Raise) this.L$10;
            Raise raise4 = (Raise) this.L$8;
            DefaultRaise defaultRaise3 = (DefaultRaise) this.L$7;
            str2 = (String) this.L$6;
            PortfolioApplicationRow portfolioApplicationRow5 = (PortfolioApplicationRow) this.L$5;
            ProductIntroConfirmationViewModel.ProductConfirmationData productConfirmationData7 = (ProductIntroConfirmationViewModel.ProductConfirmationData) this.L$4;
            Object obj10 = this.L$3;
            Context context7 = (Context) this.L$2;
            ProductIntroConfirmationViewModel productIntroConfirmationViewModel7 = (ProductIntroConfirmationViewModel) this.L$1;
            MutableStateFlow mutableStateFlow7 = (MutableStateFlow) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                portfolioApplicationRow4 = portfolioApplicationRow5;
                i6 = i16;
                i3 = i19;
                obj7 = obj10;
                i8 = i14;
                i7 = i15;
                raise = raise4;
                mutableStateFlow5 = mutableStateFlow7;
                productConfirmationData5 = productConfirmationData7;
                raise2 = raise3;
                productIntroConfirmationViewModel5 = productIntroConfirmationViewModel7;
                context5 = context7;
                i4 = i18;
                obj8 = obj;
                i5 = i17;
                defaultRaise = defaultRaise3;
            } catch (RaiseCancellationException e2) {
                e = e2;
                obj6 = obj10;
                context4 = context7;
                portfolioApplicationRow3 = portfolioApplicationRow5;
                i3 = i19;
                defaultRaise = defaultRaise3;
                productIntroConfirmationViewModel4 = productIntroConfirmationViewModel7;
                mutableStateFlow5 = mutableStateFlow7;
                obj3 = coroutine_suspended;
                productConfirmationData4 = productConfirmationData7;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                int i20 = i3;
                PortfolioApplicationRow portfolioApplicationRow6 = portfolioApplicationRow3;
                productConfirmationData3 = productConfirmationData4;
                obj5 = obj6;
                list2 = (List) left.getOrNull();
                if (list2 != null) {
                }
                list = list2;
                viewHolderState2 = viewHolderState3;
                portfolioApplicationRow2 = portfolioApplicationRow6;
                context = context4;
                productIntroConfirmationViewModel = productIntroConfirmationViewModel4;
                uiModelCta = null;
                mutableStateFlow3 = mutableStateFlow5;
                i = i20;
                productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
                primaryCta = portfolioApplicationRow2.getPrimaryCta();
                if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$8$lambda$7;
                        invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                        return invokeSuspend$lambda$8$lambda$7;
                    }
                }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                }
            } catch (Throwable th2) {
                th = th2;
                defaultRaise = defaultRaise3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            status = ((LifeInsuranceEntity) raise2.bind((Either) obj8)).getStatus();
            i9 = i8;
            if (status == null) {
            }
        } else if (i13 == 3) {
            i3 = this.I$0;
            defaultRaise2 = (Raise) this.L$10;
            defaultRaise = (DefaultRaise) this.L$7;
            portfolioApplicationRow3 = (PortfolioApplicationRow) this.L$5;
            productConfirmationData4 = (ProductIntroConfirmationViewModel.ProductConfirmationData) this.L$4;
            obj6 = this.L$3;
            context4 = (Context) this.L$2;
            productIntroConfirmationViewModel4 = (ProductIntroConfirmationViewModel) this.L$1;
            mutableStateFlow5 = (MutableStateFlow) this.L$0;
            try {
                try {
                    ResultKt.throwOnFailure(obj);
                    obj3 = coroutine_suspended;
                    obj9 = obj;
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    obj3 = coroutine_suspended;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    int i202 = i3;
                    PortfolioApplicationRow portfolioApplicationRow62 = portfolioApplicationRow3;
                    productConfirmationData3 = productConfirmationData4;
                    obj5 = obj6;
                    list2 = (List) left.getOrNull();
                    if (list2 != null) {
                    }
                    list = list2;
                    viewHolderState2 = viewHolderState3;
                    portfolioApplicationRow2 = portfolioApplicationRow62;
                    context = context4;
                    productIntroConfirmationViewModel = productIntroConfirmationViewModel4;
                    uiModelCta = null;
                    mutableStateFlow3 = mutableStateFlow5;
                    i = i202;
                    productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
                    primaryCta = portfolioApplicationRow2.getPrimaryCta();
                    if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invokeSuspend$lambda$8$lambda$7;
                            invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                            return invokeSuspend$lambda$8$lambda$7;
                        }
                    }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                    }
                }
                List list3 = (List) defaultRaise2.bind((Either) obj9);
                defaultRaise.complete();
                left = new Either.Right(list3);
                int i2022 = i3;
                PortfolioApplicationRow portfolioApplicationRow622 = portfolioApplicationRow3;
                productConfirmationData3 = productConfirmationData4;
                obj5 = obj6;
                list2 = (List) left.getOrNull();
                if (list2 != null) {
                }
                list = list2;
                viewHolderState2 = viewHolderState3;
                portfolioApplicationRow2 = portfolioApplicationRow622;
                context = context4;
                productIntroConfirmationViewModel = productIntroConfirmationViewModel4;
                uiModelCta = null;
                mutableStateFlow3 = mutableStateFlow5;
                i = i2022;
                productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
                primaryCta = portfolioApplicationRow2.getPrimaryCta();
                if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$8$lambda$7;
                        invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                        return invokeSuspend$lambda$8$lambda$7;
                    }
                }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                }
            } catch (Throwable th3) {
                th = th3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        } else {
            if (i13 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i21 = this.I$0;
            application = (PortfolioApplicationRow) this.L$5;
            productConfirmationData3 = (ProductIntroConfirmationViewModel.ProductConfirmationData) this.L$4;
            obj5 = this.L$3;
            context = (Context) this.L$2;
            productIntroConfirmationViewModel = (ProductIntroConfirmationViewModel) this.L$1;
            mutableStateFlow3 = (MutableStateFlow) this.L$0;
            ResultKt.throwOnFailure(obj);
            i = i21;
            Object user = obj;
            UserEntity userEntity = (UserEntity) ((Either) user).getOrNull();
            if (userEntity == null || (emptyList2 = PortfolioApplicationUtils.INSTANCE.getOnBoardingHardCodedBreadCrumbs(userEntity, true, new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$3$1(productIntroConfirmationViewModel), new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$8$lambda$6$lambda$5;
                    invokeSuspend$lambda$8$lambda$6$lambda$5 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$6$lambda$5(ProductIntroConfirmationViewModel.this, context);
                    return invokeSuspend$lambda$8$lambda$6$lambda$5;
                }
            })) == null) {
                emptyList2 = CollectionsKt.emptyList();
            }
            list = emptyList2;
            obj3 = coroutine_suspended;
            viewHolderState2 = ViewHolderState.READY;
            portfolioApplicationRow2 = application;
            uiModelCta = null;
            productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
            primaryCta = portfolioApplicationRow2.getPrimaryCta();
            if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$8$lambda$7;
                    invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                    return invokeSuspend$lambda$8$lambda$7;
                }
            }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                return Unit.INSTANCE;
            }
            coroutine_suspended = obj3;
            obj5 = mutableStateFlow3.getValue();
            productConfirmationData3 = (ProductIntroConfirmationViewModel.ProductConfirmationData) obj5;
            application = productConfirmationData3.getApplication();
            portfolioApplicationId = application.getPortfolioApplicationId();
            if (portfolioApplicationId == null) {
                portfolioApplicationId = "";
            }
            str2 = portfolioApplicationId;
            i12 = WhenMappings.$EnumSwitchMapping$0[application.getProduct().ordinal()];
            if (i12 == 1 && i12 != 2) {
                if (i12 != 3) {
                    userDataSource = productIntroConfirmationViewModel.getUserDataSource();
                    this.L$0 = mutableStateFlow3;
                    this.L$1 = productIntroConfirmationViewModel;
                    this.L$2 = context;
                    this.L$3 = obj5;
                    this.L$4 = productConfirmationData3;
                    this.L$5 = application;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 4;
                    user = userDataSource.getUser(this);
                } else {
                    DefaultRaise defaultRaise4 = new DefaultRaise(false);
                    try {
                        try {
                        } catch (Throwable th4) {
                            th = th4;
                            defaultRaise = defaultRaise4;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e4) {
                        e = e4;
                        obj3 = coroutine_suspended;
                        productIntroConfirmationViewModel4 = productIntroConfirmationViewModel;
                    }
                    defaultRaise2 = defaultRaise4;
                    String lifeInsuranceId = application.getLifeInsuranceId();
                    if (lifeInsuranceId != null) {
                        try {
                        } catch (RaiseCancellationException e5) {
                            e = e5;
                        }
                        lifeInsuranceRepository = productIntroConfirmationViewModel.lifeInsuranceRepository;
                        this.L$0 = mutableStateFlow3;
                        this.L$1 = productIntroConfirmationViewModel;
                        this.L$2 = context;
                        this.L$3 = obj5;
                        this.L$4 = productConfirmationData3;
                        this.L$5 = application;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$7 = defaultRaise4;
                        this.L$8 = defaultRaise2;
                        this.L$9 = SpillingKt.nullOutSpilledVariable(lifeInsuranceId);
                        this.L$10 = defaultRaise2;
                        this.I$0 = i;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.I$4 = 0;
                        this.I$5 = 0;
                        this.I$6 = 0;
                        this.label = 2;
                        obj8 = lifeInsuranceRepository.getLifeInsurance(lifeInsuranceId, this);
                        if (obj8 != coroutine_suspended) {
                            raise2 = defaultRaise2;
                            raise = raise2;
                            obj7 = obj5;
                            context5 = context;
                            productIntroConfirmationViewModel5 = productIntroConfirmationViewModel;
                            i8 = 0;
                            i6 = 0;
                            i5 = 0;
                            i4 = 0;
                            portfolioApplicationRow4 = application;
                            i3 = i;
                            mutableStateFlow5 = mutableStateFlow3;
                            productConfirmationData5 = productConfirmationData3;
                            defaultRaise = defaultRaise4;
                            i7 = 0;
                            try {
                            } catch (RaiseCancellationException e6) {
                                e = e6;
                                obj3 = coroutine_suspended;
                                portfolioApplicationRow3 = portfolioApplicationRow4;
                                productConfirmationData4 = productConfirmationData5;
                                obj6 = obj7;
                                context4 = context5;
                                productIntroConfirmationViewModel4 = productIntroConfirmationViewModel5;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                int i20222 = i3;
                                PortfolioApplicationRow portfolioApplicationRow6222 = portfolioApplicationRow3;
                                productConfirmationData3 = productConfirmationData4;
                                obj5 = obj6;
                                list2 = (List) left.getOrNull();
                                if (list2 != null) {
                                }
                                list = list2;
                                viewHolderState2 = viewHolderState3;
                                portfolioApplicationRow2 = portfolioApplicationRow6222;
                                context = context4;
                                productIntroConfirmationViewModel = productIntroConfirmationViewModel4;
                                uiModelCta = null;
                                mutableStateFlow3 = mutableStateFlow5;
                                i = i20222;
                                productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
                                primaryCta = portfolioApplicationRow2.getPrimaryCta();
                                if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit invokeSuspend$lambda$8$lambda$7;
                                        invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                                        return invokeSuspend$lambda$8$lambda$7;
                                    }
                                }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                                }
                            }
                            status = ((LifeInsuranceEntity) raise2.bind((Either) obj8)).getStatus();
                            i9 = i8;
                            if (status == null) {
                                i10 = i4;
                                obj6 = obj7;
                                defaultRaise2 = raise;
                                PortfolioApplicationRow portfolioApplicationRow7 = portfolioApplicationRow4;
                                int i22 = i5;
                                portfolioApplicationRow3 = portfolioApplicationRow7;
                                Object obj11 = coroutine_suspended;
                                String str4 = str2;
                                final Context context8 = context5;
                                ProductIntroConfirmationViewModel productIntroConfirmationViewModel8 = productIntroConfirmationViewModel5;
                                lifeInsuranceApplicationBreadcrumbsUseCase = productIntroConfirmationViewModel8.lifeInsuranceApplicationBreadcrumbsUseCase;
                                int i23 = i9;
                                int i24 = i7;
                                final ProductIntroConfirmationViewModel productIntroConfirmationViewModel9 = productIntroConfirmationViewModel8;
                                LifeInsuranceApplicationBreadcrumbsUseCase.Input input = new LifeInsuranceApplicationBreadcrumbsUseCase.Input(status, new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$result$1$1(productIntroConfirmationViewModel9), new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit invokeSuspend$lambda$8$lambda$4$lambda$3;
                                        invokeSuspend$lambda$8$lambda$4$lambda$3 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$4$lambda$3(ProductIntroConfirmationViewModel.this, context8);
                                        return invokeSuspend$lambda$8$lambda$4$lambda$3;
                                    }
                                });
                                this.L$0 = mutableStateFlow5;
                                this.L$1 = productIntroConfirmationViewModel9;
                                this.L$2 = context8;
                                this.L$3 = obj6;
                                this.L$4 = productConfirmationData5;
                                this.L$5 = portfolioApplicationRow3;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                this.L$7 = defaultRaise;
                                this.L$8 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(status);
                                this.L$10 = defaultRaise2;
                                this.I$0 = i3;
                                this.I$1 = i10;
                                this.I$2 = i22;
                                this.I$3 = i6;
                                this.I$4 = i24;
                                this.I$5 = i23;
                                this.label = 3;
                                obj9 = lifeInsuranceApplicationBreadcrumbsUseCase.execute2(input, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>>) this);
                                obj3 = obj11;
                                if (obj9 == obj3) {
                                }
                            } else {
                                i11 = i4;
                                obj6 = obj7;
                                defaultRaise2 = raise;
                                try {
                                } catch (RaiseCancellationException e7) {
                                    e = e7;
                                    obj3 = coroutine_suspended;
                                    portfolioApplicationRow3 = portfolioApplicationRow4;
                                    productConfirmationData4 = productConfirmationData5;
                                    context4 = context5;
                                    productIntroConfirmationViewModel4 = productIntroConfirmationViewModel5;
                                    defaultRaise.complete();
                                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                    int i202222 = i3;
                                    PortfolioApplicationRow portfolioApplicationRow62222 = portfolioApplicationRow3;
                                    productConfirmationData3 = productConfirmationData4;
                                    obj5 = obj6;
                                    list2 = (List) left.getOrNull();
                                    if (list2 != null) {
                                    }
                                    list = list2;
                                    viewHolderState2 = viewHolderState3;
                                    portfolioApplicationRow2 = portfolioApplicationRow62222;
                                    context = context4;
                                    productIntroConfirmationViewModel = productIntroConfirmationViewModel4;
                                    uiModelCta = null;
                                    mutableStateFlow3 = mutableStateFlow5;
                                    i = i202222;
                                    productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
                                    primaryCta = portfolioApplicationRow2.getPrimaryCta();
                                    if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit invokeSuspend$lambda$8$lambda$7;
                                            invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                                            return invokeSuspend$lambda$8$lambda$7;
                                        }
                                    }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                                    }
                                }
                                i10 = i11;
                                status = LifeInsuranceEntity.Status.Draft;
                                PortfolioApplicationRow portfolioApplicationRow72 = portfolioApplicationRow4;
                                int i222 = i5;
                                portfolioApplicationRow3 = portfolioApplicationRow72;
                                Object obj112 = coroutine_suspended;
                                String str42 = str2;
                                final Context context82 = context5;
                                ProductIntroConfirmationViewModel productIntroConfirmationViewModel82 = productIntroConfirmationViewModel5;
                                lifeInsuranceApplicationBreadcrumbsUseCase = productIntroConfirmationViewModel82.lifeInsuranceApplicationBreadcrumbsUseCase;
                                int i232 = i9;
                                int i242 = i7;
                                final ProductIntroConfirmationViewModel productIntroConfirmationViewModel92 = productIntroConfirmationViewModel82;
                                LifeInsuranceApplicationBreadcrumbsUseCase.Input input2 = new LifeInsuranceApplicationBreadcrumbsUseCase.Input(status, new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$result$1$1(productIntroConfirmationViewModel92), new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit invokeSuspend$lambda$8$lambda$4$lambda$3;
                                        invokeSuspend$lambda$8$lambda$4$lambda$3 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$4$lambda$3(ProductIntroConfirmationViewModel.this, context82);
                                        return invokeSuspend$lambda$8$lambda$4$lambda$3;
                                    }
                                });
                                this.L$0 = mutableStateFlow5;
                                this.L$1 = productIntroConfirmationViewModel92;
                                this.L$2 = context82;
                                this.L$3 = obj6;
                                this.L$4 = productConfirmationData5;
                                this.L$5 = portfolioApplicationRow3;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str42);
                                this.L$7 = defaultRaise;
                                this.L$8 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(status);
                                this.L$10 = defaultRaise2;
                                this.I$0 = i3;
                                this.I$1 = i10;
                                this.I$2 = i222;
                                this.I$3 = i6;
                                this.I$4 = i242;
                                this.I$5 = i232;
                                this.label = 3;
                                obj9 = lifeInsuranceApplicationBreadcrumbsUseCase.execute2(input2, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>>) this);
                                obj3 = obj112;
                                if (obj9 == obj3) {
                                    return obj3;
                                }
                                productIntroConfirmationViewModel4 = productIntroConfirmationViewModel92;
                                productConfirmationData4 = productConfirmationData5;
                                context4 = context82;
                                try {
                                } catch (RaiseCancellationException e8) {
                                    e = e8;
                                    defaultRaise.complete();
                                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                    int i2022222 = i3;
                                    PortfolioApplicationRow portfolioApplicationRow622222 = portfolioApplicationRow3;
                                    productConfirmationData3 = productConfirmationData4;
                                    obj5 = obj6;
                                    list2 = (List) left.getOrNull();
                                    if (list2 != null) {
                                    }
                                    list = list2;
                                    viewHolderState2 = viewHolderState3;
                                    portfolioApplicationRow2 = portfolioApplicationRow622222;
                                    context = context4;
                                    productIntroConfirmationViewModel = productIntroConfirmationViewModel4;
                                    uiModelCta = null;
                                    mutableStateFlow3 = mutableStateFlow5;
                                    i = i2022222;
                                    productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
                                    primaryCta = portfolioApplicationRow2.getPrimaryCta();
                                    if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit invokeSuspend$lambda$8$lambda$7;
                                            invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                                            return invokeSuspend$lambda$8$lambda$7;
                                        }
                                    }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                                    }
                                }
                                List list32 = (List) defaultRaise2.bind((Either) obj9);
                                defaultRaise.complete();
                                left = new Either.Right(list32);
                                int i20222222 = i3;
                                PortfolioApplicationRow portfolioApplicationRow6222222 = portfolioApplicationRow3;
                                productConfirmationData3 = productConfirmationData4;
                                obj5 = obj6;
                                list2 = (List) left.getOrNull();
                                if (list2 != null) {
                                    list2 = CollectionsKt.emptyList();
                                    viewHolderState3 = ViewHolderState.ERROR;
                                } else {
                                    viewHolderState3 = ViewHolderState.READY;
                                }
                                list = list2;
                                viewHolderState2 = viewHolderState3;
                                portfolioApplicationRow2 = portfolioApplicationRow6222222;
                                context = context4;
                                productIntroConfirmationViewModel = productIntroConfirmationViewModel4;
                                uiModelCta = null;
                                mutableStateFlow3 = mutableStateFlow5;
                                i = i20222222;
                                productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
                                primaryCta = portfolioApplicationRow2.getPrimaryCta();
                                if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit invokeSuspend$lambda$8$lambda$7;
                                        invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                                        return invokeSuspend$lambda$8$lambda$7;
                                    }
                                }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
                                }
                            }
                        }
                    } else {
                        context5 = context;
                        productIntroConfirmationViewModel5 = productIntroConfirmationViewModel;
                        i11 = 0;
                        i9 = 0;
                        i6 = 0;
                        portfolioApplicationRow4 = application;
                        obj6 = obj5;
                        i5 = 0;
                        i3 = i;
                        mutableStateFlow5 = mutableStateFlow3;
                        productConfirmationData5 = productConfirmationData3;
                        defaultRaise = defaultRaise4;
                        i7 = 0;
                        i10 = i11;
                        status = LifeInsuranceEntity.Status.Draft;
                        PortfolioApplicationRow portfolioApplicationRow722 = portfolioApplicationRow4;
                        int i2222 = i5;
                        portfolioApplicationRow3 = portfolioApplicationRow722;
                        Object obj1122 = coroutine_suspended;
                        String str422 = str2;
                        final Context context822 = context5;
                        ProductIntroConfirmationViewModel productIntroConfirmationViewModel822 = productIntroConfirmationViewModel5;
                        lifeInsuranceApplicationBreadcrumbsUseCase = productIntroConfirmationViewModel822.lifeInsuranceApplicationBreadcrumbsUseCase;
                        int i2322 = i9;
                        int i2422 = i7;
                        final ProductIntroConfirmationViewModel productIntroConfirmationViewModel922 = productIntroConfirmationViewModel822;
                        LifeInsuranceApplicationBreadcrumbsUseCase.Input input22 = new LifeInsuranceApplicationBreadcrumbsUseCase.Input(status, new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$result$1$1(productIntroConfirmationViewModel922), new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$8$lambda$4$lambda$3;
                                invokeSuspend$lambda$8$lambda$4$lambda$3 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$4$lambda$3(ProductIntroConfirmationViewModel.this, context822);
                                return invokeSuspend$lambda$8$lambda$4$lambda$3;
                            }
                        });
                        this.L$0 = mutableStateFlow5;
                        this.L$1 = productIntroConfirmationViewModel922;
                        this.L$2 = context822;
                        this.L$3 = obj6;
                        this.L$4 = productConfirmationData5;
                        this.L$5 = portfolioApplicationRow3;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(str422);
                        this.L$7 = defaultRaise;
                        this.L$8 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(status);
                        this.L$10 = defaultRaise2;
                        this.I$0 = i3;
                        this.I$1 = i10;
                        this.I$2 = i2222;
                        this.I$3 = i6;
                        this.I$4 = i2422;
                        this.I$5 = i2322;
                        this.label = 3;
                        obj9 = lifeInsuranceApplicationBreadcrumbsUseCase.execute2(input22, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>>) this);
                        obj3 = obj1122;
                        if (obj9 == obj3) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            obj3 = coroutine_suspended;
            Wizard.Type type22 = Wizard.Type.ShareInvesting;
            datamanager = productIntroConfirmationViewModel.dataManager;
            Map<String, String> mapOf2 = MapsKt.mapOf(TuplesKt.to("applicationId", str2));
            this.L$0 = mutableStateFlow3;
            this.L$1 = productIntroConfirmationViewModel;
            this.L$2 = context;
            this.L$3 = obj5;
            this.L$4 = productConfirmationData3;
            this.L$5 = application;
            this.L$6 = str2;
            this.L$7 = type22;
            uiModelCta = null;
            this.L$8 = null;
            this.L$9 = null;
            this.L$10 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 1;
            obj4 = datamanager.getWizardFlows(null, type22, mapOf2, this);
            if (obj4 != obj3) {
                return obj3;
            }
            type = type22;
            i2 = i;
            productConfirmationData2 = productConfirmationData3;
            portfolioApplicationRow = application;
            context2 = context;
            mutableStateFlow4 = mutableStateFlow3;
            str = str2;
            obj2 = obj5;
            productIntroConfirmationViewModel2 = productIntroConfirmationViewModel;
            apiResult = (ApiResult) obj4;
            if (!(apiResult instanceof ApiResult.Success)) {
                context3 = context2;
                productIntroConfirmationViewModel3 = productIntroConfirmationViewModel2;
                emptyList = PortfolioApplicationUtils.INSTANCE.getWizardDrivenBreadCrumbs(type, ((Wizard) ((ApiResult.Success) apiResult).getValue()).getBreadcrumb(), str, new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$1(productIntroConfirmationViewModel2), new Function1() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj12) {
                        Unit invokeSuspend$lambda$8$lambda$1;
                        invokeSuspend$lambda$8$lambda$1 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$1(ProductIntroConfirmationViewModel.this, context2, (AppRoute.RouteTo) obj12);
                        return invokeSuspend$lambda$8$lambda$1;
                    }
                });
                viewHolderState = ViewHolderState.READY;
            } else {
                context3 = context2;
                productIntroConfirmationViewModel3 = productIntroConfirmationViewModel2;
                if (!(apiResult instanceof ApiResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                emptyList = CollectionsKt.emptyList();
                viewHolderState = ViewHolderState.ERROR;
            }
            list = emptyList;
            productConfirmationData3 = productConfirmationData2;
            portfolioApplicationRow2 = portfolioApplicationRow;
            obj5 = obj2;
            viewHolderState2 = viewHolderState;
            mutableStateFlow3 = mutableStateFlow4;
            productIntroConfirmationViewModel = productIntroConfirmationViewModel3;
            context = context3;
            i = i2;
            productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4 = new ProductIntroConfirmationViewModel$setupBreadcrumbs$1$2$4(productIntroConfirmationViewModel);
            primaryCta = portfolioApplicationRow2.getPrimaryCta();
            if (mutableStateFlow3.compareAndSet(obj5, ProductIntroConfirmationViewModel.ProductConfirmationData.copy$default(productConfirmationData3, PortfolioApplicationRow.copy$default(portfolioApplicationRow2, null, null, null, null, null, null, primaryCta != null ? UiModelCta.copy$default(primaryCta, null, null, ProductIntroConfirmationViewModel.ProductIntroConfirmationAction.ContinueFlow.INSTANCE, 3, null) : uiModelCta, null, null, null, null, null, viewHolderState2, null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel$setupBreadcrumbs$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$8$lambda$7;
                    invokeSuspend$lambda$8$lambda$7 = ProductIntroConfirmationViewModel$setupBreadcrumbs$1.invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel.this, context);
                    return invokeSuspend$lambda$8$lambda$7;
                }
            }, list, true, productIntroConfirmationViewModel$setupBreadcrumbs$1$2$4, false, 274367, null), null, null, null, null, 30, null))) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$8$lambda$1(ProductIntroConfirmationViewModel productIntroConfirmationViewModel, Context context, AppRoute.RouteTo routeTo) {
        productIntroConfirmationViewModel.continueFlow(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$8$lambda$4$lambda$3(ProductIntroConfirmationViewModel productIntroConfirmationViewModel, Context context) {
        productIntroConfirmationViewModel.continueFlow(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$8$lambda$6$lambda$5(ProductIntroConfirmationViewModel productIntroConfirmationViewModel, Context context) {
        productIntroConfirmationViewModel.continueFlow(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$8$lambda$7(ProductIntroConfirmationViewModel productIntroConfirmationViewModel, Context context) {
        productIntroConfirmationViewModel.setupBreadcrumbs(context);
        return Unit.INSTANCE;
    }
}
