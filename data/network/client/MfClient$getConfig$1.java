package com.moneyfarm.data.network.client;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.data.legacy.Config;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.Callback;

/* compiled from: MfClient.kt */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J(\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\bH\u0016J \u0010\t\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/moneyfarm/data/network/client/MfClient$getConfig$1", "Lretrofit2/Callback;", "Lcom/moneyfarm/data/legacy/Config;", "onResponse", "", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Call;", Response.TYPE, "Lretrofit2/Response;", "onFailure", g.g, "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfClient$getConfig$1 implements Callback<Config> {
    final /* synthetic */ MfClientManager.MFCallback<Config> $callback;
    final /* synthetic */ MfClient this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public MfClient$getConfig$1(MfClientManager.MFCallback<? super Config> mFCallback, MfClient mfClient) {
        this.$callback = mFCallback;
        this.this$0 = mfClient;
    }

    @Override // retrofit2.Callback
    public void onResponse(Call<Config> call, retrofit2.Response<Config> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        MfClientManager.MFCallback<Config> mFCallback = this.$callback;
        final MfClient mfClient = this.this$0;
        NetworkExtensionKt.handleResponse(null, call, response, mFCallback, new Function2() { // from class: com.moneyfarm.data.network.client.MfClient$getConfig$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onResponse$lambda$0;
                onResponse$lambda$0 = MfClient$getConfig$1.onResponse$lambda$0(MfClient.this, (Activity) obj, (MfError) obj2);
                return onResponse$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResponse$lambda$0(MfClient mfClient, Activity activity, MfError error) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(error, "error");
        mfClient.notifyError(new Pair(activity, error));
        return Unit.INSTANCE;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<Config> call, Throwable t) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t, "t");
        NetworkExtensionKt.handleFailure(call, t, this.$callback);
    }
}
