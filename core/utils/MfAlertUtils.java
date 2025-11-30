package com.moneyfarm.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.Window;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.compose.DialogNavigator;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.utils.TypefaceUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.ArrayUtils;
import org.koin.java.KoinJavaComponent;

/* compiled from: MfAlertUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/core/utils/MfAlertUtils;", "", "<init>", "()V", "ErrorDialogInfo", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfAlertUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MfAlertUtils.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/core/utils/MfAlertUtils$ErrorDialogInfo;", "", "title", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ErrorDialogInfo {
        public static final int $stable = 0;
        private final String message;
        private final String title;

        public static /* synthetic */ ErrorDialogInfo copy$default(ErrorDialogInfo errorDialogInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorDialogInfo.title;
            }
            if ((i & 2) != 0) {
                str2 = errorDialogInfo.message;
            }
            return errorDialogInfo.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ErrorDialogInfo copy(String title, String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ErrorDialogInfo(title, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorDialogInfo)) {
                return false;
            }
            ErrorDialogInfo errorDialogInfo = (ErrorDialogInfo) other;
            return Intrinsics.areEqual(this.title, errorDialogInfo.title) && Intrinsics.areEqual(this.message, errorDialogInfo.message);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "ErrorDialogInfo(title=" + this.title + ", message=" + this.message + ")";
        }

        public ErrorDialogInfo(String title, String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: MfAlertUtils.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\nJ&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ&\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ0\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ.\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\nH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\nH\u0002J$\u0010\u0013\u001a\u00020\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ&\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ&\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ&\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012J&\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ&\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012J&\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ0\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012J0\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ:\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ:\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJD\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJD\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ0\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ0\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ:\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ:\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fJN\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJN\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJX\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJX\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJD\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJD\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJN\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJN\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\fJd\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0002Jd\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0002Jp\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0002Jl\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010#\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0002J\u001a\u0010%\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020&H\u0002J\u0018\u0010'\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0005H\u0002¨\u0006)²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/core/utils/MfAlertUtils$Companion;", "", "<init>", "()V", "showError", "Landroidx/appcompat/app/AlertDialog;", "context", "Landroid/content/Context;", "error", "Lcom/moneyfarm/data/network/model/MfError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "onOkClick", "Landroid/content/DialogInterface$OnClickListener;", "showErrorWithRetry", "onRetryClick", "getErrorDialogInfoFromError", "Lcom/moneyfarm/core/utils/MfAlertUtils$ErrorDialogInfo;", "getBugReportBody", "", "addBugReport", "", "builder", "Landroidx/appcompat/app/AlertDialog$Builder;", "errorBody", "showMessage", "message", "Landroid/text/Spanned;", "btnPositiveListener", "iconRes", "", "title", "btnPositiveLabel", "btnNegativeLabel", "btnNegativeListener", "bugReportBody", "spannedMessage", "showMessageOnMainThread", "customizeTitle", "", "customize", DialogNavigator.NAME, "app_playStoreRelease", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: MfAlertUtils.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MfError.TYPE.values().length];
                try {
                    iArr[MfError.TYPE.BadRequest.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MfError.TYPE.ServerMaintenance.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MfError.TYPE.Offline.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MfError.TYPE.RequestTimeout.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MfError.TYPE.Canceled.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MfError.TYPE.AuthenticationFailed.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[MfError.TYPE.InvalidUser.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[MfError.TYPE.ParsingError.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[MfError.TYPE.ConnectionError.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[MfError.TYPE.InternalServerError.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[MfError.TYPE.AlreadyRegistered.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[MfError.TYPE.DeveloperError.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[MfError.TYPE.UnknownServerError.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[MfError.TYPE.ApplicationError.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AlertDialog showError(Context context, MfError error) {
            return showErrorWithRetry(context, error, (DialogInterface.OnClickListener) null, (DialogInterface.OnClickListener) null);
        }

        public final AlertDialog showError(Context context, MfErrorEntity error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return showErrorWithRetry(context, error, (DialogInterface.OnClickListener) null, (DialogInterface.OnClickListener) null);
        }

        public final AlertDialog showError(Context context, MfError error, DialogInterface.OnClickListener onOkClick) {
            return showErrorWithRetry(context, error, onOkClick, (DialogInterface.OnClickListener) null);
        }

        public final AlertDialog showErrorWithRetry(Context context, MfError error, DialogInterface.OnClickListener onRetryClick) {
            return showErrorWithRetry(context, error, (DialogInterface.OnClickListener) null, onRetryClick);
        }

        public final AlertDialog showErrorWithRetry(Context context, MfError error, DialogInterface.OnClickListener onOkClick, DialogInterface.OnClickListener onRetryClick) {
            if (context == null) {
                return null;
            }
            MfError mfError = error == null ? MfError.INSTANCE.get() : error;
            ErrorDialogInfo errorDialogInfoFromError = getErrorDialogInfoFromError(mfError);
            return showMessage(context, 0, errorDialogInfoFromError.getTitle(), errorDialogInfoFromError.getMessage(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), onOkClick, onRetryClick != null ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12993getAlertErrorActionRetryJxLJQgU(), new MfSParam[0]) : null, onRetryClick, getBugReportBody(mfError));
        }

        public final AlertDialog showErrorWithRetry(Context context, MfErrorEntity error, DialogInterface.OnClickListener onOkClick, DialogInterface.OnClickListener onRetryClick) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (context == null) {
                return null;
            }
            ErrorDialogInfo errorDialogInfoFromError = getErrorDialogInfoFromError(error);
            return showMessage(context, 0, errorDialogInfoFromError.getTitle(), errorDialogInfoFromError.getMessage(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), onOkClick, onRetryClick != null ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12993getAlertErrorActionRetryJxLJQgU(), new MfSParam[0]) : null, onRetryClick, getBugReportBody(error));
        }

        private final ErrorDialogInfo getErrorDialogInfoFromError(MfError error) {
            String m12700smithersCeaDx_A;
            String smithers;
            String str;
            if (error == null) {
                error = MfError.INSTANCE.get();
            }
            int i = WhenMappings.$EnumSwitchMapping$0[error.getType().ordinal()];
            if (i == 1) {
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12999getAlertErrorGenericTitleJxLJQgU(), new MfSParam[0]);
                if (!ArrayUtils.isEmpty(error.getErrorsDescriptions())) {
                    String[] errorsDescriptions = error.getErrorsDescriptions();
                    Intrinsics.checkNotNull(errorsDescriptions);
                    String str2 = errorsDescriptions[0];
                    if (str2 != null && str2.length() != 0) {
                        String[] errorsDescriptions2 = error.getErrorsDescriptions();
                        Intrinsics.checkNotNull(errorsDescriptions2);
                        m12700smithersCeaDx_A = errorsDescriptions2[0];
                        Intrinsics.checkNotNull(m12700smithersCeaDx_A);
                        smithers = MfS.INSTANCE.smithers(m12700smithersCeaDx_A, new MfSParam[0]);
                        str = m12700smithersCeaDx_A2;
                    }
                }
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12998getAlertErrorGenericMessageJxLJQgU(), new MfSParam[0]);
                smithers = MfS.INSTANCE.smithers(m12700smithersCeaDx_A, new MfSParam[0]);
                str = m12700smithersCeaDx_A2;
            } else if (i == 2) {
                str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13001getAlertErrorMaintenanceTitleJxLJQgU(), new MfSParam[0]);
                smithers = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13000getAlertErrorMaintenanceMessageJxLJQgU(), new MfSParam[0]);
            } else if (i == 3 || i == 4) {
                str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13656getErrorOfflineTitleJxLJQgU(), new MfSParam[0]);
                smithers = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13655getErrorOfflineMessageJxLJQgU(), new MfSParam[0]);
            } else {
                str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12999getAlertErrorGenericTitleJxLJQgU(), new MfSParam[0]);
                smithers = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12998getAlertErrorGenericMessageJxLJQgU(), new MfSParam[0]);
            }
            return new ErrorDialogInfo(str, smithers);
        }

        private final ErrorDialogInfo getErrorDialogInfoFromError(MfErrorEntity error) {
            String m12700smithersCeaDx_A;
            String m12700smithersCeaDx_A2;
            if (error instanceof MfErrorEntity.BadRequest) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12999getAlertErrorGenericTitleJxLJQgU(), new MfSParam[0]);
                Object firstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) ((MfErrorEntity.BadRequest) error).getErrorDescriptions());
                String str = (String) firstOrNull;
                if (str == null || str.length() == 0) {
                    firstOrNull = null;
                }
                String str2 = (String) firstOrNull;
                if (str2 == null) {
                    str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12998getAlertErrorGenericMessageJxLJQgU(), new MfSParam[0]);
                }
                m12700smithersCeaDx_A2 = MfS.INSTANCE.smithers(str2, new MfSParam[0]);
            } else if (error instanceof MfErrorEntity.ServerMaintenance) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13001getAlertErrorMaintenanceTitleJxLJQgU(), new MfSParam[0]);
                m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13000getAlertErrorMaintenanceMessageJxLJQgU(), new MfSParam[0]);
            } else if ((error instanceof MfErrorEntity.Offline) || (error instanceof MfErrorEntity.RequestTimeout)) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13656getErrorOfflineTitleJxLJQgU(), new MfSParam[0]);
                m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13655getErrorOfflineMessageJxLJQgU(), new MfSParam[0]);
            } else {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12999getAlertErrorGenericTitleJxLJQgU(), new MfSParam[0]);
                m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12998getAlertErrorGenericMessageJxLJQgU(), new MfSParam[0]);
            }
            return new ErrorDialogInfo(m12700smithersCeaDx_A, m12700smithersCeaDx_A2);
        }

        private final String getBugReportBody(MfError error) {
            switch (WhenMappings.$EnumSwitchMapping$0[error.getType().ordinal()]) {
                case 1:
                    if (error.getErrorsDescriptions() != null) {
                        String[] errorsDescriptions = error.getErrorsDescriptions();
                        Intrinsics.checkNotNull(errorsDescriptions);
                        if (!(errorsDescriptions.length == 0)) {
                            return null;
                        }
                    }
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String format = String.format("Bad Request Error.\n\nRequest: [%s] %s", Arrays.copyOf(new Object[]{String.valueOf(error.getStatusCode()), error.getErrorDescription()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    return format;
                case 8:
                    String errorDescription = error.getErrorDescription();
                    if (errorDescription != null && errorDescription.length() != 0) {
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        String format2 = String.format("Parsing Error: %s", Arrays.copyOf(new Object[]{error.getErrorDescription()}, 1));
                        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                        return format2;
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    return null;
                case 9:
                    return null;
                case 10:
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String format3 = String.format("Internal Server Error.\n\nRequest: [%s] %s", Arrays.copyOf(new Object[]{String.valueOf(error.getStatusCode()), error.getErrorDescription()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
                    return format3;
                case 11:
                    return null;
                case 12:
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                    String format4 = String.format("Generic Error: %s -- %s", Arrays.copyOf(new Object[]{String.valueOf(error.getErrorLine()), error.getErrorDescription()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format4, "format(...)");
                    return format4;
                case 13:
                    StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                    String format5 = String.format("Server Error.\n\nRequest: [%s] %s", Arrays.copyOf(new Object[]{String.valueOf(error.getStatusCode()), error.getErrorDescription()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format5, "format(...)");
                    return format5;
                case 14:
                    StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                    String format6 = String.format("Application error: line: %s, description: %s", Arrays.copyOf(new Object[]{String.valueOf(error.getErrorLine()), error.getErrorDescription()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format6, "format(...)");
                    return format6;
                default:
                    String errorDescription2 = error.getErrorDescription();
                    if (errorDescription2 == null || errorDescription2.length() == 0) {
                        return null;
                    }
                    StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                    String format7 = String.format("Error: %s", Arrays.copyOf(new Object[]{error.getErrorDescription()}, 1));
                    Intrinsics.checkNotNullExpressionValue(format7, "format(...)");
                    return format7;
            }
        }

        private final String getBugReportBody(MfErrorEntity error) {
            if ((error instanceof MfErrorEntity.Canceled) || (error instanceof MfErrorEntity.AuthenticationFailed)) {
                return null;
            }
            if (error instanceof MfErrorEntity.ParsingError) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format("Parsing Error: %s", Arrays.copyOf(new Object[]{error.getCause()}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            }
            if (!(error instanceof MfErrorEntity.ServerMaintenance) && !(error instanceof MfErrorEntity.Offline) && !(error instanceof MfErrorEntity.RequestTimeout)) {
                if (error instanceof MfErrorEntity.InternalServerError) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    MfErrorEntity.InternalServerError internalServerError = (MfErrorEntity.InternalServerError) error;
                    String format2 = String.format("Internal Server Error.\n\nRequest: [%s] %s", Arrays.copyOf(new Object[]{String.valueOf(internalServerError.getStatusCode()), internalServerError.getErrorMessage()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                    return format2;
                }
                if (error instanceof MfErrorEntity.BadRequest) {
                    MfErrorEntity.BadRequest badRequest = (MfErrorEntity.BadRequest) error;
                    if (!badRequest.getErrorDescriptions().isEmpty()) {
                        return null;
                    }
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String format3 = String.format("Bad Request Error.\n\nRequest: [%s] %s", Arrays.copyOf(new Object[]{String.valueOf(badRequest.getStatusCode()), badRequest.getErrorMessage()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
                    return format3;
                }
                if (error instanceof MfErrorEntity.AlreadyRegistered) {
                    return null;
                }
                if (error instanceof MfErrorEntity.UnknownServerError) {
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                    MfErrorEntity.UnknownServerError unknownServerError = (MfErrorEntity.UnknownServerError) error;
                    String format4 = String.format("Server Error.\n\nRequest: [%s] %s", Arrays.copyOf(new Object[]{String.valueOf(unknownServerError.getStatusCode()), unknownServerError.getErrorDescriptions()}, 2));
                    Intrinsics.checkNotNullExpressionValue(format4, "format(...)");
                    return format4;
                }
                if (error instanceof MfErrorEntity.ApplicationError) {
                    StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                    String format5 = String.format("Application error: %s", Arrays.copyOf(new Object[]{error.getCause()}, 1));
                    Intrinsics.checkNotNullExpressionValue(format5, "format(...)");
                    return format5;
                }
            }
            return null;
        }

        private final void addBugReport(final Context context, AlertDialog.Builder builder, final String errorBody) {
            if (context == null || errorBody == null) {
                return;
            }
            builder.setNeutralButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13002getAlertErrorReportBugJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.core.utils.MfAlertUtils$Companion$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MfAlertUtils.Companion.addBugReport$lambda$2(context, errorBody, dialogInterface, i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void addBugReport$lambda$2(Context context, String str, DialogInterface dialogInterface, int i) {
            long j;
            UserEntity.Contacts contacts;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13095getBugReportEmailAndroidSubjectJxLJQgU(), new MfSParam[0]);
                String str2 = null;
                Lazy inject$default = KoinJavaComponent.inject$default(UserDataSource.class, null, null, 6, null);
                UserEntity cachedUserEntity = addBugReport$lambda$2$lambda$1(inject$default).getCachedUserEntity();
                String externalId = cachedUserEntity != null ? cachedUserEntity.getExternalId() : null;
                UserEntity cachedUserEntity2 = addBugReport$lambda$2$lambda$1(inject$default).getCachedUserEntity();
                if (cachedUserEntity2 != null && (contacts = cachedUserEntity2.getContacts()) != null) {
                    str2 = contacts.getEmail();
                }
                MfS.Companion companion = MfS.INSTANCE;
                String m13094getBugReportEmailAndroidBodyJxLJQgU = MfSSmithersKey.INSTANCE.m13094getBugReportEmailAndroidBodyJxLJQgU();
                MfSParam[] mfSParamArr = new MfSParam[7];
                MfSParam.Key.AccountId accountId = MfSParam.Key.AccountId.INSTANCE;
                if (externalId == null) {
                    externalId = "guest";
                }
                mfSParamArr[0] = new MfSParam(accountId, externalId);
                MfSParam.Key.Email email = MfSParam.Key.Email.INSTANCE;
                if (str2 == null) {
                    str2 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                }
                mfSParamArr[1] = new MfSParam(email, str2);
                mfSParamArr[2] = new MfSParam(MfSParam.Key.VersionName.INSTANCE, packageInfo.versionName);
                MfSParam.Key.VersionCode versionCode = MfSParam.Key.VersionCode.INSTANCE;
                if (Build.VERSION.SDK_INT >= 28) {
                    j = packageInfo.getLongVersionCode();
                } else {
                    j = packageInfo.versionCode;
                }
                mfSParamArr[3] = new MfSParam(versionCode, String.valueOf(j));
                mfSParamArr[4] = new MfSParam(MfSParam.Key.AndroidVersionName.INSTANCE, Build.VERSION.RELEASE.toString());
                mfSParamArr[5] = new MfSParam(MfSParam.Key.ApiLevel.INSTANCE, String.valueOf(Build.VERSION.SDK_INT));
                mfSParamArr[6] = new MfSParam(MfSParam.Key.ErrorBody.INSTANCE, str);
                String m12700smithersCeaDx_A2 = companion.m12700smithersCeaDx_A(m13094getBugReportEmailAndroidBodyJxLJQgU, mfSParamArr);
                CommonUtils.Companion companion2 = CommonUtils.INSTANCE;
                String string = context.getString(R.string.email_bug_report);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                companion2.startActivityEmail(context, string, m12700smithersCeaDx_A, m12700smithersCeaDx_A2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private static final UserDataSource addBugReport$lambda$2$lambda$1(Lazy<? extends UserDataSource> lazy) {
            return lazy.getValue();
        }

        public final AlertDialog showMessage(Context context, String message) {
            return showMessage(context, 0, (String) null, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, Spanned message) {
            return showMessage(context, 0, (String) null, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, String message, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, 0, (String) null, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, Spanned message, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, 0, (String) null, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String message) {
            return showMessage(context, iconRes, (String) null, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, Spanned message) {
            return showMessage(context, iconRes, (String) null, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, String title, String message) {
            return showMessage(context, 0, title, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, String title, Spanned message) {
            return showMessage(context, 0, title, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String title, String message) {
            return showMessage(context, iconRes, title, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String title, Spanned message) {
            return showMessage(context, iconRes, title, message, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, String title, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, 0, title, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, String title, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, 0, title, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String title, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, iconRes, title, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String title, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, iconRes, title, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, 0, (String) null, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, 0, (String) null, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, iconRes, (String) null, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener) {
            return showMessage(context, iconRes, (String) null, message, btnPositiveLabel, btnPositiveListener, (String) null, (DialogInterface.OnClickListener) null, (String) null);
        }

        public final AlertDialog showMessage(Context context, String title, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, 0, title, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        public final AlertDialog showMessage(Context context, String title, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, 0, title, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String title, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, iconRes, title, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String title, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, iconRes, title, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        public final AlertDialog showMessage(Context context, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, 0, (String) null, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        public final AlertDialog showMessage(Context context, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, 0, (String) null, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, iconRes, (String) null, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        public final AlertDialog showMessage(Context context, int iconRes, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener) {
            return showMessage(context, iconRes, (String) null, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, (String) null);
        }

        private final AlertDialog showMessage(Context context, int iconRes, String title, String message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener, String bugReportBody) {
            return showMessage(context, iconRes, title, message, null, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, bugReportBody);
        }

        private final AlertDialog showMessage(Context context, int iconRes, String title, Spanned message, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener, String bugReportBody) {
            return showMessage(context, iconRes, title, null, message, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, bugReportBody);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AlertDialog showMessage(final Context context, final int iconRes, final String title, final String message, final Spanned spannedMessage, final String btnPositiveLabel, final DialogInterface.OnClickListener btnPositiveListener, final String btnNegativeLabel, final DialogInterface.OnClickListener btnNegativeListener, final String bugReportBody) {
            if (context == null) {
                return null;
            }
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                return showMessageOnMainThread(context, iconRes, title, message, spannedMessage, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, bugReportBody);
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moneyfarm.core.utils.MfAlertUtils$Companion$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MfAlertUtils.Companion.showMessage$lambda$3(context, iconRes, title, message, spannedMessage, btnPositiveLabel, btnPositiveListener, btnNegativeLabel, btnNegativeListener, bugReportBody);
                }
            });
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showMessage$lambda$3(Context context, int i, String str, String str2, Spanned spanned, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, String str5) {
            MfAlertUtils.INSTANCE.showMessageOnMainThread(context, i, str, str2, spanned, str3, onClickListener, str4, onClickListener2, str5);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final AlertDialog showMessageOnMainThread(Context context, int iconRes, String title, String message, Spanned spannedMessage, String btnPositiveLabel, DialogInterface.OnClickListener btnPositiveListener, String btnNegativeLabel, DialogInterface.OnClickListener btnNegativeListener, String bugReportBody) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            if (iconRes != 0) {
                builder.setIcon(iconRes);
            }
            if (title != null) {
                String str = title;
                if (str.length() > 0) {
                    builder.setTitle(customizeTitle(context, str));
                }
            }
            if (spannedMessage != null) {
                Spanned spanned = spannedMessage;
                if (spanned.length() > 0) {
                    builder.setMessage(spanned);
                    if (btnPositiveLabel != null) {
                        String str2 = btnPositiveLabel;
                        if (str2.length() > 0) {
                            builder.setPositiveButton(str2, btnPositiveListener);
                        }
                    }
                    if (btnNegativeLabel != null) {
                        String str3 = btnNegativeLabel;
                        if (str3.length() > 0) {
                            builder.setNegativeButton(str3, btnNegativeListener);
                        }
                    }
                    addBugReport(context, builder, bugReportBody);
                    if (!(context instanceof Activity) && isNotAttached.isNotAttached((Activity) context)) {
                        return null;
                    }
                    AlertDialog show = builder.show();
                    Intrinsics.checkNotNullExpressionValue(show, "show(...)");
                    return customize(context, show);
                }
            }
            if (message != null) {
                String str4 = message;
                if (str4.length() > 0) {
                    builder.setMessage(str4);
                }
            }
            if (btnPositiveLabel != null) {
            }
            if (btnNegativeLabel != null) {
            }
            addBugReport(context, builder, bugReportBody);
            if (!(context instanceof Activity)) {
            }
            AlertDialog show2 = builder.show();
            Intrinsics.checkNotNullExpressionValue(show2, "show(...)");
            return customize(context, show2);
        }

        private final Spanned customizeTitle(Context context, CharSequence title) {
            String hexString = Integer.toHexString(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.TextLabelRegular));
            Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
            String str = "#" + StringsKt.takeLast(hexString, 6);
            return CommonUtils.INSTANCE.fromHtmlCompat("<font color='" + str + "'>" + ((Object) title) + "</font>");
        }

        private final AlertDialog customize(Context context, AlertDialog dialog) {
            TypefaceUtils.INSTANCE.setTypeface(context, com.moneyfarm.designSystem.R.font.font_family_inter_regular, dialog.findViewById(android.R.id.content));
            CustomizationUtils.INSTANCE.setViewTreeTextColor(dialog.findViewById(android.R.id.content), DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.TextLabelLight));
            int i = com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular;
            Button button = dialog.getButton(-1);
            if (button != null) {
                DSExtensionsKt.setTextColorRes(button, i);
            }
            Button button2 = dialog.getButton(-2);
            if (button2 != null) {
                DSExtensionsKt.setTextColorRes(button2, i);
            }
            Button button3 = dialog.getButton(-3);
            if (button3 != null) {
                DSExtensionsKt.setTextColorRes(button3, i);
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(R.drawable.selection_view_border);
            }
            return dialog;
        }
    }
}
