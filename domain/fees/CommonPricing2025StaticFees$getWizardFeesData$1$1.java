package com.moneyfarm.domain.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CommonPricing2025StaticFees.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.fees.CommonPricing2025StaticFees$getWizardFeesData$1$1", f = "CommonPricing2025StaticFees.kt", i = {0, 0, 0, 1, 1, 1}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE, ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE}, m = "invokeSuspend", n = {"headingTitle", "headingSubtitle", "isSippV2", "headingTitle", "headingSubtitle", "isSippV2"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes9.dex */
public final class CommonPricing2025StaticFees$getWizardFeesData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GetStaticFeesUseCase $getStaticFeesUseCase;
    final /* synthetic */ PlatformEntity $platform;
    final /* synthetic */ String $productId;
    final /* synthetic */ MutableStateFlow<FeesUtils.FeesUI> $this_apply;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;

    /* compiled from: CommonPricing2025StaticFees.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonPricing2025StaticFees$getWizardFeesData$1$1(String str, PlatformEntity platformEntity, GetStaticFeesUseCase getStaticFeesUseCase, MutableStateFlow<FeesUtils.FeesUI> mutableStateFlow, Continuation<? super CommonPricing2025StaticFees$getWizardFeesData$1$1> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$platform = platformEntity;
        this.$getStaticFeesUseCase = getStaticFeesUseCase;
        this.$this_apply = mutableStateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonPricing2025StaticFees$getWizardFeesData$1$1(this.$productId, this.$platform, this.$getStaticFeesUseCase, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CommonPricing2025StaticFees$getWizardFeesData$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b4, code lost:
    
        if (r10.collect(new com.moneyfarm.domain.fees.CommonPricing2025StaticFees$getWizardFeesData$1$1.AnonymousClass1<>(), r9) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final boolean areEqual;
        String str;
        final String str2;
        final String str3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            areEqual = Intrinsics.areEqual(this.$productId, ProductEntity.SIPPDiscretionaryV2.getKey());
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$platform.ordinal()];
            if (i2 == 1) {
                str = null;
                str2 = null;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17695getWizardComponentFeesTitleDiscretionaryJxLJQgU(), new MfSParam[0]);
                str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17691getWizardComponentFeesSubtitleDiscretionaryJxLJQgU(), new MfSParam[0]);
            }
            this.L$0 = str2;
            this.L$1 = str;
            this.Z$0 = areEqual;
            this.label = 1;
            if (this.$getStaticFeesUseCase.invoke(this.$platform, this) != coroutine_suspended) {
                str3 = str;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new KotlinNothingValueException();
        }
        areEqual = this.Z$0;
        str3 = (String) this.L$1;
        str2 = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        StateFlow<GetStaticFeesUseCase.State> state = this.$getStaticFeesUseCase.getState();
        final MutableStateFlow<FeesUtils.FeesUI> mutableStateFlow = this.$this_apply;
        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
        this.Z$0 = areEqual;
        this.label = 2;
    }
}
