package com.moneyfarm.sections.productintro.detail;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.productintro.ProductIntroType;
import com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel$renderInfo$1", f = "ProductIntroDetailViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {43, 104}, m = "invokeSuspend", n = {"$this$update$iv", "prevValue$iv", g.h, "$i$f$update", "$i$a$-update-ProductIntroDetailViewModel$renderInfo$1$1", "$this$update$iv", "prevValue$iv", g.h, "$i$f$update", "$i$a$-update-ProductIntroDetailViewModel$renderInfo$1$1"}, s = {"L$0", "L$3", "L$4", "I$0", "I$1", "L$0", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$renderInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProductIntroType $productIntroType;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductIntroType.values().length];
            try {
                iArr[ProductIntroType.THEMATICS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductIntroType.GS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel$renderInfo$1(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, Continuation<? super ProductIntroDetailViewModel$renderInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = productIntroDetailViewModel;
        this.$productIntroType = productIntroType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductIntroDetailViewModel$renderInfo$1(this.this$0, this.$productIntroType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductIntroDetailViewModel$renderInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x02f3  */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.String, com.moneyfarm.ui.models.NotificationUiModel, com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel$ProductIntro$InfoBarData] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0173 -> B:6:0x017f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x01dd -> B:7:0x02ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x02e4 -> B:7:0x02ed). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProductIntroDetailViewModel.ProductIntro productIntro;
        MutableStateFlow mutableStateFlow;
        ProductIntroType productIntroType;
        ProductIntroDetailViewModel productIntroDetailViewModel;
        MutableStateFlow mutableStateFlow2;
        int i;
        Object obj2;
        MutableStateFlow mutableStateFlow3;
        ProductIntroDetailViewModel.ProductIntro productIntro2;
        final ProductIntroDetailViewModel productIntroDetailViewModel2;
        Object obj3;
        int i2;
        PortfolioConstraintAmountRange portfolioConstraintAmountRange;
        ProductIntroDetailViewModel.ProductIntro productIntro3;
        Object obj4;
        int i3;
        ThematicThresholdUseCase thematicThresholdUseCase;
        ProductIntroDetailViewModel.ProductIntro.Action discoverGsCTA;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        int i5 = 3;
        int i6 = 2;
        int i7 = 1;
        int i8 = 0;
        if (i4 == 0) {
            productIntro = null;
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0.mProductIntroFlow;
            productIntroType = this.$productIntroType;
            productIntroDetailViewModel = this.this$0;
            mutableStateFlow2 = mutableStateFlow;
            i = 0;
            obj2 = mutableStateFlow2.getValue();
            ProductIntroDetailViewModel.ProductIntro productIntro4 = (ProductIntroDetailViewModel.ProductIntro) obj2;
            i3 = WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()];
            if (i3 == i7) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i9 = this.I$2;
            int i10 = this.I$0;
            String str = (String) this.L$8;
            String str2 = (String) this.L$7;
            String str3 = (String) this.L$6;
            List list = (List) this.L$5;
            Object obj5 = this.L$3;
            ProductIntroDetailViewModel productIntroDetailViewModel3 = (ProductIntroDetailViewModel) this.L$2;
            ProductIntroType productIntroType2 = (ProductIntroType) this.L$1;
            productIntro = null;
            MutableStateFlow mutableStateFlow4 = (MutableStateFlow) this.L$0;
            ResultKt.throwOnFailure(obj);
            int i11 = 1;
            int i12 = i10;
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            int i13 = i9;
            Object createGsCTA = obj;
            MutableStateFlow mutableStateFlow5 = mutableStateFlow4;
            obj4 = obj5;
            ProductIntroDetailViewModel productIntroDetailViewModel4 = productIntroDetailViewModel3;
            ProductIntroType productIntroType3 = productIntroType2;
            List list2 = list;
            ProductIntroDetailViewModel.ProductIntro.Action action = (ProductIntroDetailViewModel.ProductIntro.Action) createGsCTA;
            ?? r8 = productIntro;
            discoverGsCTA = productIntroDetailViewModel4.getDiscoverGsCTA();
            i2 = i8;
            ProductIntroDetailViewModel.ProductIntro productIntro5 = new ProductIntroDetailViewModel.ProductIntro(str4, r8, str5, str6, i13, r8, r8, list2, action, discoverGsCTA);
            productIntro2 = r8;
            i = i12;
            mutableStateFlow3 = mutableStateFlow5;
            productIntro3 = productIntro5;
            productIntroType = productIntroType3;
            int i14 = 3;
            int i15 = 2;
            if (!mutableStateFlow3.compareAndSet(obj4, productIntro3)) {
                return Unit.INSTANCE;
            }
            i8 = i2;
            productIntro = productIntro2;
            mutableStateFlow2 = mutableStateFlow3;
            i5 = i14;
            i7 = i11;
            productIntroDetailViewModel = productIntroDetailViewModel4;
            i6 = i15;
            obj2 = mutableStateFlow2.getValue();
            ProductIntroDetailViewModel.ProductIntro productIntro42 = (ProductIntroDetailViewModel.ProductIntro) obj2;
            i3 = WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()];
            if (i3 == i7) {
                i2 = i8;
                productIntro2 = productIntro;
                thematicThresholdUseCase = productIntroDetailViewModel.thematicThresholdUseCase;
                this.L$0 = mutableStateFlow2;
                this.L$1 = productIntroType;
                this.L$2 = productIntroDetailViewModel;
                this.L$3 = obj2;
                this.L$4 = SpillingKt.nullOutSpilledVariable(productIntro42);
                this.L$5 = productIntro2;
                this.L$6 = productIntro2;
                this.L$7 = productIntro2;
                this.L$8 = productIntro2;
                this.I$0 = i;
                this.I$1 = i2;
                this.label = i7;
                obj3 = thematicThresholdUseCase.invoke(this);
                if (obj3 != coroutine_suspended) {
                    mutableStateFlow3 = mutableStateFlow2;
                    productIntroDetailViewModel2 = productIntroDetailViewModel;
                    portfolioConstraintAmountRange = (PortfolioConstraintAmountRange) ((Either) obj3).getOrNull();
                    if (portfolioConstraintAmountRange == null) {
                        String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16272getProductIntroCommonTitleJxLJQgU(), new MfSParam[i2]);
                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16741getProductIntroThematicsTitleJxLJQgU(), new MfSParam[i2]);
                        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16740getProductIntroThematicsMarkdownJxLJQgU(), new MfSParam[i2]);
                        int i16 = R.drawable.illustration_thematics_plant_large;
                        String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16594getProductIntroHeadingEsgOptionJxLJQgU(), new MfSParam[i2]);
                        ProductIntroDetailViewModel.ProductIntro.InfoItem[] infoItemArr = new ProductIntroDetailViewModel.ProductIntro.InfoItem[3];
                        infoItemArr[i2] = new ProductIntroDetailViewModel.ProductIntro.InfoItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16735getProductIntroThematicsInfo1TitleJxLJQgU(), new MfSParam[i2]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16734getProductIntroThematicsInfo1MarkdownJxLJQgU(), new MfSParam[i2]), null, 4, null);
                        infoItemArr[1] = new ProductIntroDetailViewModel.ProductIntro.InfoItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16737getProductIntroThematicsInfo2TitleJxLJQgU(), new MfSParam[i2]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16736getProductIntroThematicsInfo2MarkdownJxLJQgU(), new MfSParam[i2]), null, 4, null);
                        String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16739getProductIntroThematicsInfo3TitleJxLJQgU(), new MfSParam[i2]);
                        MfS.Companion companion = MfS.INSTANCE;
                        String m16738getProductIntroThematicsInfo3MarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m16738getProductIntroThematicsInfo3MarkdownJxLJQgU();
                        MfSParam[] mfSParamArr = new MfSParam[2];
                        mfSParamArr[i2] = new MfSParam(MfSParam.Key.Threshold.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, portfolioConstraintAmountRange.getMin(), false, null, 4, null));
                        i14 = 3;
                        i11 = 1;
                        mfSParamArr[1] = new MfSParam((MfSParam.Key) MfSParam.Key.RiskLevel.INSTANCE, 3);
                        i15 = 2;
                        infoItemArr[2] = new ProductIntroDetailViewModel.ProductIntro.InfoItem(m12700smithersCeaDx_A4, companion.m12700smithersCeaDx_A(m16738getProductIntroThematicsInfo3MarkdownJxLJQgU, mfSParamArr), null, 4, null);
                        ProductIntroDetailViewModel.ProductIntro productIntro6 = new ProductIntroDetailViewModel.ProductIntro(m4toTextrcJrKQc, null, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, i16, m12700smithersCeaDx_A3, null, CollectionsKt.listOf((Object[]) infoItemArr), new ProductIntroDetailViewModel.ProductIntro.Action(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16733getProductIntroThematicsCtaCreateJxLJQgU(), new MfSParam[i2]), new View.OnClickListener() { // from class: com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$2$lambda$1$lambda$0(ProductIntroDetailViewModel.this, view);
                            }
                        }), null);
                        productIntroDetailViewModel4 = productIntroDetailViewModel2;
                        obj4 = obj2;
                        productIntro3 = productIntro6;
                    } else {
                        i14 = 3;
                        i11 = 1;
                        i15 = 2;
                        productIntroDetailViewModel4 = productIntroDetailViewModel2;
                        productIntro3 = productIntro2;
                        obj4 = obj2;
                    }
                    if (!mutableStateFlow3.compareAndSet(obj4, productIntro3)) {
                    }
                }
            } else {
                if (i3 != i6) {
                    throw new NoWhenBranchMatchedException();
                }
                String m4toTextrcJrKQc2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16268getProductIntroAdviceExecutionGoldmanIncomeViewTitleJxLJQgU(), new MfSParam[i8]);
                String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16267getProductIntroAdviceExecutionGoldmanIncomeTitleJxLJQgU(), new MfSParam[i8]);
                i11 = i7;
                String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16266getProductIntroAdviceExecutionGoldmanIncomeMarkdownJxLJQgU(), new MfSParam[i8]);
                int i17 = R.drawable.ic_product_gs_income;
                ProductIntroDetailViewModel.ProductIntro.InfoItem[] infoItemArr2 = new ProductIntroDetailViewModel.ProductIntro.InfoItem[i5];
                int i18 = i6;
                infoItemArr2[i8] = new ProductIntroDetailViewModel.ProductIntro.InfoItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16261getProductIntroAdviceExecutionGoldmanIncomeInfo1TitleJxLJQgU(), new MfSParam[i8]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16260getProductIntroAdviceExecutionGoldmanIncomeInfo1MarkdownJxLJQgU(), new MfSParam[i8]), null, 4, null);
                infoItemArr2[i11] = new ProductIntroDetailViewModel.ProductIntro.InfoItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16263getProductIntroAdviceExecutionGoldmanIncomeInfo2TitleJxLJQgU(), new MfSParam[i8]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16262getProductIntroAdviceExecutionGoldmanIncomeInfo2MarkdownJxLJQgU(), new MfSParam[i8]), null, 4, null);
                infoItemArr2[i18] = new ProductIntroDetailViewModel.ProductIntro.InfoItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16265getProductIntroAdviceExecutionGoldmanIncomeInfo3TitleJxLJQgU(), new MfSParam[i8]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16264getProductIntroAdviceExecutionGoldmanIncomeInfo3MarkdownJxLJQgU(), new MfSParam[i8]), null, 4, null);
                List listOf = CollectionsKt.listOf((Object[]) infoItemArr2);
                this.L$0 = mutableStateFlow2;
                this.L$1 = productIntroType;
                this.L$2 = productIntroDetailViewModel;
                this.L$3 = obj2;
                this.L$4 = SpillingKt.nullOutSpilledVariable(productIntro42);
                this.L$5 = listOf;
                this.L$6 = m12700smithersCeaDx_A6;
                this.L$7 = m12700smithersCeaDx_A5;
                this.L$8 = m4toTextrcJrKQc2;
                this.I$0 = i;
                this.I$1 = i8;
                this.I$2 = i17;
                this.label = i18;
                createGsCTA = productIntroDetailViewModel.getCreateGsCTA(this);
                if (createGsCTA != coroutine_suspended) {
                    i12 = i;
                    str4 = m4toTextrcJrKQc2;
                    str5 = m12700smithersCeaDx_A5;
                    str6 = m12700smithersCeaDx_A6;
                    i13 = i17;
                    mutableStateFlow5 = mutableStateFlow2;
                    productIntroDetailViewModel4 = productIntroDetailViewModel;
                    productIntroType3 = productIntroType;
                    list2 = listOf;
                    obj4 = obj2;
                    ProductIntroDetailViewModel.ProductIntro.Action action2 = (ProductIntroDetailViewModel.ProductIntro.Action) createGsCTA;
                    ?? r82 = productIntro;
                    discoverGsCTA = productIntroDetailViewModel4.getDiscoverGsCTA();
                    i2 = i8;
                    ProductIntroDetailViewModel.ProductIntro productIntro52 = new ProductIntroDetailViewModel.ProductIntro(str4, r82, str5, str6, i13, r82, r82, list2, action2, discoverGsCTA);
                    productIntro2 = r82;
                    i = i12;
                    mutableStateFlow3 = mutableStateFlow5;
                    productIntro3 = productIntro52;
                    productIntroType = productIntroType3;
                    int i142 = 3;
                    int i152 = 2;
                    if (!mutableStateFlow3.compareAndSet(obj4, productIntro3)) {
                    }
                }
            }
            return coroutine_suspended;
        }
        int i19 = this.I$0;
        Object obj6 = this.L$3;
        productIntroDetailViewModel2 = (ProductIntroDetailViewModel) this.L$2;
        ProductIntroType productIntroType4 = (ProductIntroType) this.L$1;
        mutableStateFlow3 = (MutableStateFlow) this.L$0;
        ResultKt.throwOnFailure(obj);
        obj3 = obj;
        obj2 = obj6;
        productIntroType = productIntroType4;
        productIntro2 = null;
        i = i19;
        i2 = 0;
        portfolioConstraintAmountRange = (PortfolioConstraintAmountRange) ((Either) obj3).getOrNull();
        if (portfolioConstraintAmountRange == null) {
        }
        if (!mutableStateFlow3.compareAndSet(obj4, productIntro3)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$lambda$1$lambda$0(ProductIntroDetailViewModel productIntroDetailViewModel, View view) {
        Trackers trackers;
        AppRouter appRouter;
        LiveEvent mActivityEventLiveEvent;
        trackers = productIntroDetailViewModel.trackers;
        trackers.trackEvent(new TrackableEvent.OpenThematicFlow());
        appRouter = productIntroDetailViewModel.appRouter;
        AppRouter.navigateTo$default(appRouter, view.getContext(), new AppRoute.RouteToThematicFlow(null, null, 3, null), false, 4, null);
        mActivityEventLiveEvent = productIntroDetailViewModel.getMActivityEventLiveEvent();
        mActivityEventLiveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
    }
}
