package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.authentication.ParameterBuilder;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.data.network.service.MfAuth0MfaApi;
import com.moneyfarm.data.p002enum.Platform;
import com.salesforce.marketingcloud.push.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* compiled from: MfAuth0.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/network/model/Auth0Challenge;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfAuth0$challenge$2", f = "MfAuth0.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class MfAuth0$challenge$2 extends SuspendLambda implements Function1<Continuation<? super Auth0Challenge>, Object> {
    final /* synthetic */ String $authenticatorId;
    final /* synthetic */ String $challengeType;
    final /* synthetic */ String $mfaToken;
    int label;
    final /* synthetic */ MfAuth0 this$0;

    /* compiled from: MfAuth0.kt */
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfAuth0$challenge$2(MfAuth0 mfAuth0, String str, String str2, String str3, Continuation<? super MfAuth0$challenge$2> continuation) {
        super(1, continuation);
        this.this$0 = mfAuth0;
        this.$mfaToken = str;
        this.$challengeType = str2;
        this.$authenticatorId = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MfAuth0$challenge$2(this.this$0, this.$mfaToken, this.$challengeType, this.$authenticatorId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Auth0Challenge> continuation) {
        return ((MfAuth0$challenge$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Platform platform;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        MfAuth0MfaApi auth0Api = this.this$0.getAuth0Api();
        Pair[] pairArr = new Pair[1];
        String platformKey = this.this$0.getPlatformManager().getPlatformKey();
        Platform[] values = Platform.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                platform = null;
                break;
            }
            platform = values[i2];
            Platform platform2 = platform;
            if (platformKey != null && StringsKt.equals(platformKey, platform2.getKey(), true)) {
                break;
            }
            i2++;
        }
        Platform platform3 = platform;
        if ((platform3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[platform3.ordinal()]) == 1) {
            str = g.h;
        } else {
            str = "en";
        }
        pairArr[0] = TuplesKt.to("x-request-language", str);
        Map<String, String> mutableMapOf = MapsKt.mutableMapOf(pairArr);
        Pair[] pairArr2 = {TuplesKt.to(ParameterBuilder.CLIENT_ID_KEY, this.this$0.auth0.getClientId()), TuplesKt.to("mfa_token", this.$mfaToken), TuplesKt.to("challenge_type", this.$challengeType), TuplesKt.to("authenticator_id", this.$authenticatorId)};
        this.label = 1;
        Object challenge = auth0Api.challenge(mutableMapOf, MapsKt.mutableMapOf(pairArr2), this);
        return challenge == coroutine_suspended ? coroutine_suspended : challenge;
    }
}
