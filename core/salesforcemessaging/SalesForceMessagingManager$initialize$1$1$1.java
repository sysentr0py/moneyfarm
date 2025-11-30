package com.moneyfarm.core.salesforcemessaging;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.repository.UserRepository;
import com.salesforce.android.smi.network.api.auth.UserVerificationProvider;
import com.salesforce.android.smi.network.api.auth.UserVerificationToken;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* compiled from: SalesForceMessagingManager.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager$initialize$1$1$1", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "userVerificationChallenge", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken;", "reason", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SalesForceMessagingManager$initialize$1$1$1 implements UserVerificationProvider {
    final /* synthetic */ SalesForceMessagingManager $this_run;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SalesForceMessagingManager$initialize$1$1$1(SalesForceMessagingManager salesForceMessagingManager) {
        this.$this_run = salesForceMessagingManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.salesforce.android.smi.network.api.auth.UserVerificationProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object userVerificationChallenge(UserVerificationProvider.ChallengeReason challengeReason, Continuation<? super UserVerificationToken> continuation) {
        SalesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1 salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1;
        int i;
        UserRepository userRepository;
        UserVerificationToken.UserVerificationType userVerificationType;
        String str;
        if (continuation instanceof SalesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1) {
            salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1 = (SalesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1) continuation;
            if ((salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.label & Integer.MIN_VALUE) != 0) {
                salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.label -= Integer.MIN_VALUE;
                Object obj = salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserVerificationToken.UserVerificationType userVerificationType2 = UserVerificationToken.UserVerificationType.JWT;
                    userRepository = this.$this_run.userRepository;
                    salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.L$0 = SpillingKt.nullOutSpilledVariable(challengeReason);
                    salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.L$1 = userVerificationType2;
                    salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.label = 1;
                    Object userJWT = userRepository.getUserJWT(salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1);
                    if (userJWT == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = userJWT;
                    userVerificationType = userVerificationType2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    userVerificationType = (UserVerificationToken.UserVerificationType) salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) ((Either) obj).getOrNull();
                if (str == null) {
                    str = "";
                }
                return new UserVerificationToken(userVerificationType, str);
            }
        }
        salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1 = new SalesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1(this, continuation);
        Object obj2 = salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = salesForceMessagingManager$initialize$1$1$1$userVerificationChallenge$1.label;
        if (i != 0) {
        }
        str = (String) ((Either) obj2).getOrNull();
        if (str == null) {
        }
        return new UserVerificationToken(userVerificationType, str);
    }
}
