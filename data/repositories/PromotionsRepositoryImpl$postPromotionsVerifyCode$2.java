package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.promotions.VerifyCodeResponse;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.promotions.VerifyCodeResponseEntity;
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
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/promotions/VerifyCodeResponseEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PromotionsRepositoryImpl$postPromotionsVerifyCode$2", f = "PromotionsRepositoryImpl.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PromotionsRepositoryImpl$postPromotionsVerifyCode$2 extends SuspendLambda implements Function1<Continuation<? super VerifyCodeResponseEntity>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ PlatformEntity $platform;
    int label;
    final /* synthetic */ PromotionsRepositoryImpl this$0;

    /* compiled from: PromotionsRepositoryImpl.kt */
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
    public PromotionsRepositoryImpl$postPromotionsVerifyCode$2(PromotionsRepositoryImpl promotionsRepositoryImpl, String str, PlatformEntity platformEntity, Continuation<? super PromotionsRepositoryImpl$postPromotionsVerifyCode$2> continuation) {
        super(1, continuation);
        this.this$0 = promotionsRepositoryImpl;
        this.$code = str;
        this.$platform = platformEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PromotionsRepositoryImpl$postPromotionsVerifyCode$2(this.this$0, this.$code, this.$platform, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super VerifyCodeResponseEntity> continuation) {
        return ((PromotionsRepositoryImpl$postPromotionsVerifyCode$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str2 = this.$code;
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$platform.ordinal()];
            if (i2 == 1) {
                str = "GB";
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "IT";
            }
            this.label = 1;
            obj = mfClientManagerDelegate.postPromotionsVerifyCode(str2, str, "Moneyfarm", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        VerifyCodeResponse verifyCodeResponse = (VerifyCodeResponse) obj;
        return new VerifyCodeResponseEntity(verifyCodeResponse.isValid(), verifyCodeResponse.getDescription());
    }
}
