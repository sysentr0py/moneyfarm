package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import java.math.BigDecimal;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMFees.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMFees$renderFees$1", f = "VMFees.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMFees$renderFees$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ VMFees this$0;

    /* compiled from: VMFees.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMFees$renderFees$1(VMFees vMFees, Continuation<? super VMFees$renderFees$1> continuation) {
        super(2, continuation);
        this.this$0 = vMFees;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMFees$renderFees$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMFees$renderFees$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PortfolioProductType portfolioProductType;
        VMFees vMFees;
        PortfolioConstraintCreation[] portfolioConstraintCreationArr;
        BigDecimal bigDecimal;
        PortfolioConstraintCreation portfolioConstraintCreation;
        PortfolioConstraintAmountRange range;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VMFees vMFees2 = this.this$0;
            Datamanager datamanager = vMFees2.getDatamanager();
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.this$0.getDatamanager().getPlatformEntity().ordinal()];
            if (i2 == 1) {
                portfolioProductType = PortfolioProductType.MfmItGiaDis;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                portfolioProductType = PortfolioProductType.MfmGbGia;
            }
            this.L$0 = vMFees2;
            this.label = 1;
            Object portfolioSuggestionRules = datamanager.portfolioSuggestionRules(portfolioProductType.getKey(), this);
            if (portfolioSuggestionRules == coroutine_suspended) {
                return coroutine_suspended;
            }
            vMFees = vMFees2;
            obj = portfolioSuggestionRules;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vMFees = (VMFees) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        int i3 = 0;
        if (either instanceof Either.Right) {
            portfolioConstraintCreationArr = PortfolioConstraintCreation.INSTANCE.parseConstraints((Map) ((Either.Right) either).getValue());
        } else if (either instanceof Either.Left) {
            portfolioConstraintCreationArr = new PortfolioConstraintCreation[0];
        } else {
            throw new NoWhenBranchMatchedException();
        }
        PortfolioConstraintCreation[] portfolioConstraintCreationArr2 = portfolioConstraintCreationArr;
        int length = portfolioConstraintCreationArr2.length;
        while (true) {
            bigDecimal = null;
            if (i3 >= length) {
                portfolioConstraintCreation = null;
                break;
            }
            portfolioConstraintCreation = portfolioConstraintCreationArr2[i3];
            if (portfolioConstraintCreation.getReason() == PortfolioConstraintCreation.Reason.MinimumOneTimePersonalContributionAmount) {
                break;
            }
            i3++;
        }
        PortfolioConstraintCreation portfolioConstraintCreation2 = portfolioConstraintCreation;
        if (portfolioConstraintCreation2 != null && (range = portfolioConstraintCreation2.getRange()) != null) {
            bigDecimal = range.getMin();
        }
        vMFees.minimumInvestedAmount = bigDecimal;
        this.this$0.fetchPromoCodes();
        return Unit.INSTANCE;
    }
}
