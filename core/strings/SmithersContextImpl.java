package com.moneyfarm.core.strings;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.Platform;
import io.sentry.protocol.Message;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmithersContext.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/core/strings/SmithersContextImpl;", "Lcom/moneyfarm/core/strings/SmithersContext;", "<init>", "()V", "smithers", "", "key", "Lcom/moneyfarm/i18n/MfSSmithersKey;", Message.JsonKeys.PARAMS, "", "Lcom/moneyfarm/i18n/MfSParam;", "smithers-CeaDx_A", "(Ljava/lang/String;[Lcom/moneyfarm/i18n/MfSParam;)Ljava/lang/String;", "currentPlatform", "Lcom/moneyfarm/i18n/Platform;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SmithersContextImpl implements SmithersContext {
    public static final int $stable = 0;

    @Override // com.moneyfarm.core.strings.SmithersContext
    /* renamed from: smithers-CeaDx_A */
    public String mo10998smithersCeaDx_A(String key, MfSParam... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return MfS.INSTANCE.m12700smithersCeaDx_A(key, (MfSParam[]) Arrays.copyOf(params, params.length));
    }

    @Override // com.moneyfarm.core.strings.SmithersContext
    public Platform currentPlatform() {
        return MfS.INSTANCE.getCurrentPlatform();
    }
}
