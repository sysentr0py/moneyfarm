package com.moneyfarm.data.network.client;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;

/* compiled from: NetworkExtension.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\u001a\u0092\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\b2\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0004\u0018\u00010\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0004\u0018\u00010\f26\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000eH\u0000\u001aB\u0010\u0014\u001a\u0004\u0018\u00010\u0012\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0004\u0018\u00010\fH\u0000\u001a\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0000¨\u0006\u0017"}, d2 = {"handleResponse", "", ExifInterface.GPS_DIRECTION_TRUE, "", "U", "errorNotifyActivity", "Landroid/app/Activity;", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Call;", Response.TYPE, "Lretrofit2/Response;", "callback", "Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", "onError", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "activity", "Lcom/moneyfarm/data/network/model/MfError;", "error", "handleFailure", g.g, "", "data_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NetworkExtensionKt {
    public static final <T, U> void handleResponse(Activity activity, Call<T> call, retrofit2.Response<U> response, MfClientManager.MFCallback<? super U> mFCallback, Function2<? super Activity, ? super MfError, Unit> onError) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(onError, "onError");
        MfError parse = MfError.INSTANCE.parse(call, response);
        if (activity != null && parse != null) {
            onError.invoke(activity, parse);
        }
        if (mFCallback == null) {
            return;
        }
        if (parse == null) {
            mFCallback.onResponse(response != null ? response.body() : null);
        } else {
            mFCallback.onFailure(parse);
        }
    }

    public static final <T, U> MfError handleFailure(Call<T> call, Throwable th, MfClientManager.MFCallback<? super U> mFCallback) {
        Intrinsics.checkNotNullParameter(call, "call");
        MfError parse = MfError.INSTANCE.parse(call, null, th);
        if (mFCallback != null) {
            mFCallback.onFailure(parse);
        }
        return parse;
    }

    public static final MfError handleFailure(Throwable th) {
        return MfError.INSTANCE.parse(th);
    }
}
