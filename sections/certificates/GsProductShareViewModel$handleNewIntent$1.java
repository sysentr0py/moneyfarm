package com.moneyfarm.sections.certificates;

import android.content.Intent;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.sections.certificates.GsProductActivity;
import com.moneyfarm.sections.certificates.GsProductShareViewModel;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import java.io.Serializable;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GsProductShareViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.GsProductShareViewModel$handleNewIntent$1", f = "GsProductShareViewModel.kt", i = {0, 0}, l = {46}, m = "invokeSuspend", n = {"effect", "$i$a$-let-GsProductShareViewModel$handleNewIntent$1$1"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class GsProductShareViewModel$handleNewIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GsProductActivity.DestinationType $destinationType;
    final /* synthetic */ Intent $intent;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ GsProductShareViewModel this$0;

    /* compiled from: GsProductShareViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GsProductActivity.DestinationType.values().length];
            try {
                iArr[GsProductActivity.DestinationType.Purchase.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GsProductActivity.DestinationType.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GsProductActivity.DestinationType.ProductsList.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GsProductShareViewModel$handleNewIntent$1(GsProductActivity.DestinationType destinationType, Intent intent, GsProductShareViewModel gsProductShareViewModel, Continuation<? super GsProductShareViewModel$handleNewIntent$1> continuation) {
        super(2, continuation);
        this.$destinationType = destinationType;
        this.$intent = intent;
        this.this$0 = gsProductShareViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GsProductShareViewModel$handleNewIntent$1(this.$destinationType, this.$intent, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GsProductShareViewModel$handleNewIntent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String stringExtra;
        GsProductShareViewModel.SideEffect.PromptPurchaseFlow promptPurchaseFlow;
        Channel channel;
        Object obj2;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$destinationType.ordinal()];
            if (i2 == 1) {
                String stringExtra2 = this.$intent.getStringExtra("portfolio_id");
                if (stringExtra2 != null && (stringExtra = this.$intent.getStringExtra(GsProductActivity.INSTRUMENT_ID_KEY)) != null) {
                    promptPurchaseFlow = new GsProductShareViewModel.SideEffect.PromptPurchaseFlow(stringExtra2, stringExtra);
                }
                return Unit.INSTANCE;
            }
            if (i2 == 2) {
                String stringExtra3 = this.$intent.getStringExtra("portfolio_id");
                if (stringExtra3 == null) {
                    return Unit.INSTANCE;
                }
                Intent intent = this.$intent;
                if (Build.VERSION.SDK_INT >= 33) {
                    obj2 = intent.getSerializableExtra(GsProductActivity.INSTRUMENT_DETAIL_KEY, Object.class);
                } else {
                    Object serializableExtra = intent.getSerializableExtra(GsProductActivity.INSTRUMENT_DETAIL_KEY);
                    obj2 = (Serializable) (serializableExtra instanceof Object ? serializableExtra : null);
                }
                if (obj2 != null) {
                    promptPurchaseFlow = new GsProductShareViewModel.SideEffect.PromptSellFlow(stringExtra3, (DetailedInstrumentEntity) obj2);
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                String stringExtra4 = this.$intent.getStringExtra("portfolio_id");
                String stringExtra5 = this.$intent.getStringExtra(GsProductActivity.INSTRUMENT_ID_KEY);
                Intent intent2 = this.$intent;
                if (Build.VERSION.SDK_INT >= 33) {
                    obj3 = intent2.getSerializableExtra(GsProductActivity.SELECTED_TAB_KEY, GSProductCategoryTab.class);
                } else {
                    Object serializableExtra2 = intent2.getSerializableExtra(GsProductActivity.SELECTED_TAB_KEY);
                    obj3 = (Serializable) ((GSProductCategoryTab) (serializableExtra2 instanceof GSProductCategoryTab ? serializableExtra2 : null));
                }
                promptPurchaseFlow = new GsProductShareViewModel.SideEffect.ProductsList(stringExtra4, stringExtra5, (GSProductCategoryTab) obj3);
            }
            channel = this.this$0.sideEffectChannel;
            this.L$0 = SpillingKt.nullOutSpilledVariable(promptPurchaseFlow);
            this.I$0 = 0;
            this.label = 1;
            if (channel.send(promptPurchaseFlow, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
