package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.promotions.ApplyPromoResponseEntity;
import com.moneyfarm.domain.entities.promotions.PromotionEntity;
import com.moneyfarm.domain.entities.promotions.ReferralCodesResponseEntity;
import com.moneyfarm.domain.entities.promotions.VerifyCodeResponseEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: PromotionsRepository.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H¦@¢\u0006\u0002\u0010\u0007J\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003H¦@¢\u0006\u0002\u0010\u0007J\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ*\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/PromotionsRepository;", "", "getPromotions", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromotionsReferralCodes", "Lcom/moneyfarm/domain/entities/promotions/ReferralCodesResponseEntity;", "postPromotionsApplyCode", "Lcom/moneyfarm/domain/entities/promotions/ApplyPromoResponseEntity;", "code", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postPromotionsVerifyCode", "Lcom/moneyfarm/domain/entities/promotions/VerifyCodeResponseEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PromotionsRepository {
    Object getPromotions(Continuation<? super Either<? extends MfErrorEntity, ? extends List<PromotionEntity>>> continuation);

    Object getPromotionsReferralCodes(Continuation<? super Either<? extends MfErrorEntity, ReferralCodesResponseEntity>> continuation);

    Object postPromotionsApplyCode(String str, Continuation<? super Either<? extends MfErrorEntity, ApplyPromoResponseEntity>> continuation);

    Object postPromotionsVerifyCode(String str, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, VerifyCodeResponseEntity>> continuation);
}
