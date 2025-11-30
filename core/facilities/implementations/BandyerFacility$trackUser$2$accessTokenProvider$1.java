package com.moneyfarm.core.facilities.implementations;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bandyer.android_sdk.client.AccessTokenProvider;
import com.bandyer.android_sdk.client.Completion;
import com.moneyfarm.data.publicApi.VideoCallParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BandyerFacility.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¨\u0006\b"}, d2 = {"com/moneyfarm/core/facilities/implementations/BandyerFacility$trackUser$2$accessTokenProvider$1", "Lcom/bandyer/android_sdk/client/AccessTokenProvider;", "provideAccessToken", "", "userId", "", "completion", "Lcom/bandyer/android_sdk/client/Completion;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BandyerFacility$trackUser$2$accessTokenProvider$1 implements AccessTokenProvider {
    final /* synthetic */ VideoCallParams $videoCallParams;
    final /* synthetic */ BandyerFacility this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BandyerFacility$trackUser$2$accessTokenProvider$1(VideoCallParams videoCallParams, BandyerFacility bandyerFacility) {
        this.$videoCallParams = videoCallParams;
        this.this$0 = bandyerFacility;
    }

    @Override // com.bandyer.android_sdk.client.AccessTokenProvider
    public void provideAccessToken(String userId, final Completion<String> completion) {
        boolean isExpired;
        Job launch$default;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (!Intrinsics.areEqual(userId, this.$videoCallParams.getBandyerId())) {
            completion.error((Exception) new IllegalArgumentException("UserId is different from the connected one."));
            return;
        }
        isExpired = this.this$0.isExpired(this.$videoCallParams);
        if (!isExpired) {
            completion.success(this.$videoCallParams.getAccessToken());
            return;
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new BandyerFacility$trackUser$2$accessTokenProvider$1$provideAccessToken$1(this.this$0, null), 3, null);
        final BandyerFacility bandyerFacility = this.this$0;
        launch$default.invokeOnCompletion(new Function1() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$accessTokenProvider$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit provideAccessToken$lambda$1;
                provideAccessToken$lambda$1 = BandyerFacility$trackUser$2$accessTokenProvider$1.provideAccessToken$lambda$1(BandyerFacility.this, completion, (Throwable) obj);
                return provideAccessToken$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideAccessToken$lambda$1(BandyerFacility bandyerFacility, Completion completion, Throwable th) {
        String accessToken;
        VideoCallParams mCachedParams = bandyerFacility.getMCachedParams();
        if (mCachedParams != null && (accessToken = mCachedParams.getAccessToken()) != null) {
            completion.success(accessToken);
        } else {
            completion.error((Exception) new IllegalArgumentException("AccessToken cannot be null."));
        }
        return Unit.INSTANCE;
    }
}
