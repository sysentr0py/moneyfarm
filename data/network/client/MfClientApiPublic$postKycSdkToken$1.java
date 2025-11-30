package com.moneyfarm.data.network.client;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Response;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.Callback;

/* compiled from: MfClientApiPublic.kt */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00020\u0001JD\u0010\u0005\u001a\u00020\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00020\b2\u001c\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00020\nH\u0016J.\u0010\u000b\u001a\u00020\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"com/moneyfarm/data/network/client/MfClientApiPublic$postKycSdkToken$1", "Lretrofit2/Callback;", "", "", "", "onResponse", "", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Call;", Response.TYPE, "Lretrofit2/Response;", "onFailure", g.g, "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfClientApiPublic$postKycSdkToken$1 implements Callback<Map<String, ? extends Object>> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ MfClientManager.MFCallback<Map<String, ? extends Object>> $callback;
    final /* synthetic */ MfClientApiPublic this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public MfClientApiPublic$postKycSdkToken$1(Activity activity, MfClientManager.MFCallback<? super Map<String, ? extends Object>> mFCallback, MfClientApiPublic mfClientApiPublic) {
        this.$activity = activity;
        this.$callback = mFCallback;
        this.this$0 = mfClientApiPublic;
    }

    @Override // retrofit2.Callback
    public void onResponse(Call<Map<String, ? extends Object>> call, retrofit2.Response<Map<String, ? extends Object>> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        Activity activity = this.$activity;
        MfClientManager.MFCallback<Map<String, ? extends Object>> mFCallback = this.$callback;
        final MfClientApiPublic mfClientApiPublic = this.this$0;
        NetworkExtensionKt.handleResponse(activity, call, response, mFCallback, new Function2() { // from class: com.moneyfarm.data.network.client.MfClientApiPublic$postKycSdkToken$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onResponse$lambda$0;
                onResponse$lambda$0 = MfClientApiPublic$postKycSdkToken$1.onResponse$lambda$0(MfClientApiPublic.this, (Activity) obj, (MfError) obj2);
                return onResponse$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResponse$lambda$0(MfClientApiPublic mfClientApiPublic, Activity activity, MfError error) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(error, "error");
        mfClientApiPublic.notifyError(new Pair(activity, error));
        return Unit.INSTANCE;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<Map<String, ? extends Object>> call, Throwable t) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t, "t");
        this.this$0.notifyError(new Pair(this.$activity, NetworkExtensionKt.handleFailure(call, t, this.$callback)));
    }
}
