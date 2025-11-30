package com.moneyfarm.core.interactors.thematics;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.domain.repository.ProductsRepository;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicThresholdUseCase.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/interactors/thematics/ThematicThresholdUseCase;", "", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "productsRepository", "Lcom/moneyfarm/domain/repository/ProductsRepository;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/ProductsRepository;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ThematicThresholdUseCase {
    public static final int $stable = 8;
    private final Datamanager datamanager;
    private final ProductsRepository productsRepository;

    /* compiled from: ThematicThresholdUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.UK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ThematicThresholdUseCase(Datamanager datamanager, ProductsRepository productsRepository) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(productsRepository, "productsRepository");
        this.datamanager = datamanager;
        this.productsRepository = productsRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Continuation<? super Either<? extends MfErrorEntity, PortfolioConstraintAmountRange>> continuation) {
        ThematicThresholdUseCase$invoke$1 thematicThresholdUseCase$invoke$1;
        int i;
        PortfolioProductType portfolioProductType;
        Either either;
        Either right;
        if (continuation instanceof ThematicThresholdUseCase$invoke$1) {
            thematicThresholdUseCase$invoke$1 = (ThematicThresholdUseCase$invoke$1) continuation;
            if ((thematicThresholdUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                thematicThresholdUseCase$invoke$1.label -= Integer.MIN_VALUE;
                Object obj = thematicThresholdUseCase$invoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = thematicThresholdUseCase$invoke$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = WhenMappings.$EnumSwitchMapping$0[this.datamanager.getPlatform().ordinal()];
                    if (i2 == 1) {
                        portfolioProductType = PortfolioProductType.MfmItGiaDis;
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        portfolioProductType = PortfolioProductType.MfmGbGia;
                    }
                    ProductsRepository productsRepository = this.productsRepository;
                    thematicThresholdUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioProductType);
                    thematicThresholdUseCase$invoke$1.label = 1;
                    obj = productsRepository.portfolioSuggestionRules(portfolioProductType, thematicThresholdUseCase$invoke$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    PortfolioConstraintAmountRange thematicThreshold = PortfolioConstraintCreationExtKt.getThematicThreshold((PortfolioConstraintCreation[]) ((Either.Right) either).getValue());
                    return (thematicThreshold == null || (right = EitherKt.right(thematicThreshold)) == null) ? EitherKt.left(new MfErrorEntity.Undefined(new IllegalStateException("No thematic investment threshold found in constraints"))) : right;
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        thematicThresholdUseCase$invoke$1 = new ThematicThresholdUseCase$invoke$1(this, continuation);
        Object obj2 = thematicThresholdUseCase$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = thematicThresholdUseCase$invoke$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }
}
