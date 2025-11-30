package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.promotions.PromotionsResponse;
import com.moneyfarm.domain.entities.promotions.PromotionEntity;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PromotionsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PromotionsRepositoryImpl$getPromotions$2", f = "PromotionsRepositoryImpl.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PromotionsRepositoryImpl$getPromotions$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends PromotionEntity>>, Object> {
    int label;
    final /* synthetic */ PromotionsRepositoryImpl this$0;

    /* compiled from: PromotionsRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PromotionsResponse.Item.Type.values().length];
            try {
                iArr[PromotionsResponse.Item.Type.BONUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PromotionsResponse.Item.Type.DISCOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PromotionsResponse.Item.Status.values().length];
            try {
                iArr2[PromotionsResponse.Item.Status.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PromotionsResponse.Item.Status.EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PromotionsResponse.Item.Status.PENDING_ACTIVATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionsRepositoryImpl$getPromotions$2(PromotionsRepositoryImpl promotionsRepositoryImpl, Continuation<? super PromotionsRepositoryImpl$getPromotions$2> continuation) {
        super(1, continuation);
        this.this$0 = promotionsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PromotionsRepositoryImpl$getPromotions$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends PromotionEntity>> continuation) {
        return invoke2((Continuation<? super List<PromotionEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<PromotionEntity>> continuation) {
        return ((PromotionsRepositoryImpl$getPromotions$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object promotions;
        PromotionEntity.Details.Bonus bonus;
        int i;
        PromotionEntity.Type type;
        int i2;
        PromotionEntity.Status status;
        Number discountValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            promotions = mfClientManagerDelegate.getPromotions(this);
            if (promotions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            promotions = obj;
        }
        List<PromotionsResponse.Item> items = ((PromotionsResponse) promotions).getItems();
        ArrayList arrayList = new ArrayList();
        for (PromotionsResponse.Item item : items) {
            PromotionEntity promotionEntity = null;
            if (item.getType() != null && item.getStatus() != null) {
                PromotionsResponse.Item.Type type2 = item.getType();
                int i4 = type2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type2.ordinal()];
                if (i4 == 1) {
                    Number bonusAmount = item.getDetails().getBonusAmount();
                    if (bonusAmount != null) {
                        bonus = new PromotionEntity.Details.Bonus(new BigDecimal(String.valueOf(bonusAmount.doubleValue())));
                        PromotionEntity.Details details = bonus;
                        String code = item.getCode();
                        String description = item.getDescription();
                        PromotionsResponse.Item.Type type3 = item.getType();
                        if (type3 != null) {
                        }
                        if (i != 1) {
                        }
                        PromotionEntity.Type type4 = type;
                        PromotionsResponse.Item.Status status2 = item.getStatus();
                        if (status2 != null) {
                        }
                        if (i2 != 1) {
                        }
                        promotionEntity = new PromotionEntity(code, description, type4, status, item.getStartDate(), item.getEndDate(), details);
                    }
                } else {
                    if (i4 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String discountType = item.getDetails().getDiscountType();
                    if (discountType != null && (discountValue = item.getDetails().getDiscountValue()) != null) {
                        BigDecimal bigDecimal = new BigDecimal(String.valueOf(discountValue.doubleValue()));
                        List<String> discountedFeeTypes = item.getDetails().getDiscountedFeeTypes();
                        if (discountedFeeTypes != null) {
                            bonus = new PromotionEntity.Details.Discount(discountType, bigDecimal, discountedFeeTypes);
                            PromotionEntity.Details details2 = bonus;
                            String code2 = item.getCode();
                            String description2 = item.getDescription();
                            PromotionsResponse.Item.Type type32 = item.getType();
                            i = type32 != null ? -1 : WhenMappings.$EnumSwitchMapping$0[type32.ordinal()];
                            if (i != 1) {
                                type = PromotionEntity.Type.Bonus;
                            } else {
                                if (i != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                type = PromotionEntity.Type.Discount;
                            }
                            PromotionEntity.Type type42 = type;
                            PromotionsResponse.Item.Status status22 = item.getStatus();
                            i2 = status22 != null ? WhenMappings.$EnumSwitchMapping$1[status22.ordinal()] : -1;
                            if (i2 != 1) {
                                status = PromotionEntity.Status.Active;
                            } else if (i2 == 2) {
                                status = PromotionEntity.Status.Expired;
                            } else {
                                if (i2 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                status = PromotionEntity.Status.PendingActivation;
                            }
                            promotionEntity = new PromotionEntity(code2, description2, type42, status, item.getStartDate(), item.getEndDate(), details2);
                        }
                    }
                }
            }
            if (promotionEntity != null) {
                arrayList.add(promotionEntity);
            }
        }
        return arrayList;
    }
}
