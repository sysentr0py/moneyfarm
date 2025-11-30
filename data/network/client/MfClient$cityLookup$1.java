package com.moneyfarm.data.network.client;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.data.legacy.CityLookup;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Response;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.Callback;

/* compiled from: MfClient.kt */
@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J8\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\tH\u0016J(\u0010\n\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/moneyfarm/data/network/client/MfClient$cityLookup$1", "Lretrofit2/Callback;", "", "Lcom/moneyfarm/data/legacy/CityLookup;", "onResponse", "", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Call;", Response.TYPE, "Lretrofit2/Response;", "onFailure", g.g, "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfClient$cityLookup$1 implements Callback<List<? extends CityLookup>> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ MfClientManager.MFCallback<List<CityLookup>> $callback;
    final /* synthetic */ MfClient this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public MfClient$cityLookup$1(Activity activity, MfClientManager.MFCallback<? super List<CityLookup>> mFCallback, MfClient mfClient) {
        this.$activity = activity;
        this.$callback = mFCallback;
        this.this$0 = mfClient;
    }

    @Override // retrofit2.Callback
    public void onResponse(Call<List<? extends CityLookup>> call, retrofit2.Response<List<? extends CityLookup>> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        Activity activity = this.$activity;
        MfClientManager.MFCallback<List<CityLookup>> mFCallback = this.$callback;
        final MfClient mfClient = this.this$0;
        NetworkExtensionKt.handleResponse(activity, call, response, mFCallback, new Function2() { // from class: com.moneyfarm.data.network.client.MfClient$cityLookup$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onResponse$lambda$0;
                onResponse$lambda$0 = MfClient$cityLookup$1.onResponse$lambda$0(MfClient.this, (Activity) obj, (MfError) obj2);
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
    public void onFailure(Call<List<? extends CityLookup>> call, Throwable t) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t, "t");
        this.this$0.notifyError(new Pair(this.$activity, NetworkExtensionKt.handleFailure(call, t, this.$callback)));
    }
}
