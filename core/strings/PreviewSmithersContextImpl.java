package com.moneyfarm.core.strings;

import android.content.res.Resources;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.Formatters;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.Platform;
import io.sentry.protocol.Message;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SmithersContext.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/core/strings/PreviewSmithersContextImpl;", "Lcom/moneyfarm/core/strings/SmithersContext;", "resources", "Landroid/content/res/Resources;", "<init>", "(Landroid/content/res/Resources;)V", "smithers", "", "key", "Lcom/moneyfarm/i18n/MfSSmithersKey;", Message.JsonKeys.PARAMS, "", "Lcom/moneyfarm/i18n/MfSParam;", "smithers-CeaDx_A", "(Ljava/lang/String;[Lcom/moneyfarm/i18n/MfSParam;)Ljava/lang/String;", "currentPlatform", "Lcom/moneyfarm/i18n/Platform;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PreviewSmithersContextImpl implements SmithersContext {
    private final Resources resources;

    /* JADX WARN: Multi-variable type inference failed */
    public PreviewSmithersContextImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PreviewSmithersContextImpl(Resources resources) {
        this.resources = resources;
        Formatters.Companion companion = Formatters.INSTANCE;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        TimeZone timeZone = TimeZone.getDefault();
        Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
        companion.init(locale, timeZone);
        if (resources != null) {
            MfS.INSTANCE.initSmithersForPreview(resources);
        }
    }

    public /* synthetic */ PreviewSmithersContextImpl(Resources resources, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : resources);
    }

    @Override // com.moneyfarm.core.strings.SmithersContext
    /* renamed from: smithers-CeaDx_A, reason: not valid java name */
    public String mo10998smithersCeaDx_A(String key, MfSParam... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.resources != null) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(key, (MfSParam[]) Arrays.copyOf(params, params.length));
        }
        return MfSSmithersKey.INSTANCE.get(key != null ? MfSSmithersKey.m12702boximpl(key) : null);
    }

    @Override // com.moneyfarm.core.strings.SmithersContext
    public Platform currentPlatform() {
        return MfS.INSTANCE.getCurrentPlatform();
    }
}
