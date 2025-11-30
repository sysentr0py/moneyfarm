package com.moneyfarm.core.utils;

import android.app.DownloadManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.autofill.HintConstants;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import androidx.webkit.ProxyConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.domain.entities.payment.TransferInType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.SentryLogEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: CommonUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/utils/CommonUtils;", "", "<init>", "()V", "InviteBroadcastReceiver", "JisaThirdPartyContributionsBroadcastReceiver", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CommonUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CommonUtils.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/core/utils/CommonUtils$InviteBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InviteBroadcastReceiver extends BroadcastReceiver {
        public static final int $stable = 8;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle bundleOf;
            if (intent == null || (bundleOf = intent.getExtras()) == null) {
                bundleOf = BundleKt.bundleOf();
            }
            ComponentName componentName = (ComponentName) BundleCompat.getParcelable(bundleOf, "android.intent.extra.CHOSEN_COMPONENT", ComponentName.class);
            if (componentName == null) {
                return;
            }
            Trackers.Companion companion = Trackers.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("'%s' (%s)", Arrays.copyOf(new Object[]{CommonUtils.INSTANCE.getAppName(context, componentName.getPackageName()), componentName.getPackageName()}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            companion.trackEvent(new TrackableEvent.InviteSent(format));
        }
    }

    /* compiled from: CommonUtils.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/core/utils/CommonUtils$JisaThirdPartyContributionsBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class JisaThirdPartyContributionsBroadcastReceiver extends BroadcastReceiver {
        public static final int $stable = 8;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle bundleOf;
            if (intent == null || (bundleOf = intent.getExtras()) == null) {
                bundleOf = BundleKt.bundleOf();
            }
            ComponentName componentName = (ComponentName) BundleCompat.getParcelable(bundleOf, "android.intent.extra.CHOSEN_COMPONENT", ComponentName.class);
            if (componentName == null) {
                return;
            }
            Trackers.Companion companion = Trackers.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("'%s' (%s)", Arrays.copyOf(new Object[]{CommonUtils.INSTANCE.getAppName(context, componentName.getPackageName()), componentName.getPackageName()}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            companion.trackEvent(new TrackableEvent.JisaThirdPartyContributionsShared(format));
        }
    }

    /* compiled from: CommonUtils.kt */
    @Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ$\u0010\u000f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J$\u0010\u0014\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0013J>\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0019J>\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0019J$\u0010\u001b\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\f\u001a\u0004\u0018\u00010\rJ(\u0010\"\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007J4\u0010&\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010(\u001a\u00020)H\u0002J*\u0010*\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007J*\u0010+\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007J\b\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u001a\u0010/\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u00100\u001a\u00020\u0007H\u0002J\u001a\u00101\u001a\u0002022\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u00103\u001a\u0004\u0018\u00010\u0007J\u0010\u00104\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u000106J\u0018\u00104\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u00020\u0019J\u0010\u00108\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u000106J\u0018\u00109\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020=J\"\u0010>\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010?\u001a\u00020\u0007J\"\u0010@\u001a\u00020\u00132\f\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010B2\f\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010BJ\u0010\u0010D\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0002J\u0016\u0010E\u001a\u00020;2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u0007J\u0016\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020IJ \u0010J\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010K\u001a\u00020\u0007¨\u0006L"}, d2 = {"Lcom/moneyfarm/core/utils/CommonUtils$Companion;", "", "<init>", "()V", "fromHtmlCompat", "Landroid/text/Spanned;", "text", "", "getValidURL", "url", "startSettingsActivity", "", "context", "Landroid/content/Context;", "startAppDetailsSettingsActivity", "startActivityUri", "uri", "Landroid/net/Uri;", "skipPasscodeOnResume", "", "startActivityURL", "startUrlCustomTab", "showTitle", "showSharing", "skipPasscodeExtraTimeMillis", "", "startUriCustomTab", "startActivityDial", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "startActivityPDF", "fileUri", "goToUpdateOSSetting", "handleResetPassword", "Landroidx/appcompat/app/AlertDialog;", "startActivityEmail", HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "subject", SentryLogEvent.JsonKeys.BODY, "startActivityShare", "intentChooserTitle", "receiverIntent", "Landroid/content/Intent;", "startActivityShareInvite", "startActivityShareThirdPartyContributionsPaymentDetails", "getPendingIntentFlags", "", "openPlayStoreDetail", "openPlayStoreSearch", "keyword", "getAppName", "", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "showKeyboard", "view", "Landroid/view/View;", "delay", "closeKeyboard", "writeFile", "file", "Ljava/io/File;", "inputStream", "Ljava/io/InputStream;", "download", "filename", "equals", "list1", "", "list2", "getDownloadFilename", "getPublicDownloadsDirFile", "getTransferInPdfFileName", TypedValues.Custom.S_REFERENCE, "type", "Lcom/moneyfarm/domain/entities/payment/TransferInType;", "copyToClipboard", "label", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: CommonUtils.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TransferInType.values().length];
                try {
                    iArr[TransferInType.ISA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TransferInType.SIPP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Spanned fromHtmlCompat(String text) {
            String replace$default;
            if (text == null || (replace$default = StringsKt.replace$default(text, "\\n", "<br>", false, 4, (Object) null)) == null) {
                return null;
            }
            return Html.fromHtml(replace$default, 0);
        }

        private final String getValidURL(String url) {
            if (url == null || StringsKt.startsWith$default(url, IConstantsKt.HTTP_SCHEMA, false, 2, (Object) null) || StringsKt.startsWith$default(url, IConstantsKt.HTTPS_SCHEMA, false, 2, (Object) null)) {
                return url;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%s%s", Arrays.copyOf(new Object[]{IConstantsKt.HTTP_SCHEMA, url}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final void startSettingsActivity(Context context) {
            if (context == null) {
                return;
            }
            try {
                context.startActivity(new Intent("android.settings.SETTINGS"));
            } catch (Exception unused) {
                MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12994getAlertErrorActivityNotFoundJxLJQgU(), new MfSParam[0]));
            }
        }

        public final void startAppDetailsSettingsActivity(Context context) {
            if (context == null) {
                return;
            }
            try {
                context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").addCategory("android.intent.category.DEFAULT").setData(Uri.parse("package:" + context.getPackageName())).addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).addFlags(1073741824).addFlags(8388608));
            } catch (Exception unused) {
                MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12994getAlertErrorActivityNotFoundJxLJQgU(), new MfSParam[0]));
            }
        }

        public static /* synthetic */ void startActivityUri$default(Companion companion, Context context, Uri uri, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            companion.startActivityUri(context, uri, z);
        }

        public final void startActivityUri(Context context, Uri uri, boolean skipPasscodeOnResume) {
            if (context == null || uri == null) {
                return;
            }
            if (skipPasscodeOnResume) {
                try {
                    if (context instanceof MfAbsPinActivity) {
                        MfAbsPinActivity.skipPasscodeOnResume$default((MfAbsPinActivity) context, 0L, 1, null);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (skipPasscodeOnResume && (context instanceof MfAbsPinActivity)) {
                        ((MfAbsPinActivity) context).undoSkipPasscodeOnResume();
                    }
                    MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12994getAlertErrorActivityNotFoundJxLJQgU(), new MfSParam[0]));
                    return;
                }
            }
            context.startActivity(new Intent("android.intent.action.VIEW").setData(uri));
        }

        public static /* synthetic */ void startActivityURL$default(Companion companion, Context context, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            companion.startActivityURL(context, str, z);
        }

        public final void startActivityURL(Context context, String url, boolean skipPasscodeOnResume) {
            if (url == null) {
                return;
            }
            String validURL = getValidURL(url);
            startActivityUri(context, validURL != null ? Uri.parse(validURL) : null, skipPasscodeOnResume);
        }

        public static /* synthetic */ void startUrlCustomTab$default(Companion companion, Context context, String str, boolean z, boolean z2, boolean z3, long j, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            if ((i & 16) != 0) {
                z3 = false;
            }
            if ((i & 32) != 0) {
                j = 0;
            }
            companion.startUrlCustomTab(context, str, z, z2, z3, j);
        }

        public static /* synthetic */ void startUriCustomTab$default(Companion companion, Context context, Uri uri, boolean z, boolean z2, boolean z3, long j, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            if ((i & 16) != 0) {
                z3 = false;
            }
            if ((i & 32) != 0) {
                j = 0;
            }
            companion.startUriCustomTab(context, uri, z, z2, z3, j);
        }

        public final void startUriCustomTab(Context context, Uri uri, boolean showTitle, boolean showSharing, boolean skipPasscodeOnResume, long skipPasscodeExtraTimeMillis) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (skipPasscodeOnResume && (context instanceof MfAbsPinActivity)) {
                ((MfAbsPinActivity) context).skipPasscodeOnResume(skipPasscodeExtraTimeMillis);
            }
            CustomTabsIntent.Builder showTitle2 = new CustomTabsIntent.Builder().setShowTitle(showTitle);
            r6.intValue();
            r6 = showSharing ? 1 : null;
            showTitle2.setShareState(r6 != null ? r6.intValue() : 2).build().launchUrl(context, uri);
        }

        public static /* synthetic */ void startActivityDial$default(Companion companion, Context context, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            companion.startActivityDial(context, str, z);
        }

        public final void startActivityDial(Context context, String phoneNumber, boolean skipPasscodeOnResume) {
            if (context == null || phoneNumber == null) {
                return;
            }
            if (skipPasscodeOnResume) {
                try {
                    if (context instanceof MfAbsPinActivity) {
                        MfAbsPinActivity.skipPasscodeOnResume$default((MfAbsPinActivity) context, 0L, 1, null);
                    }
                } catch (Exception unused) {
                    if (skipPasscodeOnResume && (context instanceof MfAbsPinActivity)) {
                        ((MfAbsPinActivity) context).undoSkipPasscodeOnResume();
                    }
                    MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12994getAlertErrorActivityNotFoundJxLJQgU(), new MfSParam[0]));
                    return;
                }
            }
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            intent.setData(Uri.parse(IConstantsKt.TEL + phoneNumber));
            context.startActivity(intent);
        }

        public final void startActivityPDF(final Context context, Uri fileUri) {
            Intent data;
            if (context == null || fileUri == null) {
                return;
            }
            if (StringsKt.equals(fileUri.getScheme(), ProxyConfig.MATCH_HTTP, true) || StringsKt.equals(fileUri.getScheme(), "https", true)) {
                Intent dataAndType = new Intent(new Intent("android.intent.action.VIEW")).setDataAndType(fileUri, "application/pdf");
                data = dataAndType.resolveActivity(context.getPackageManager()) == null ? new Intent("android.intent.action.VIEW").setData(fileUri) : dataAndType;
            } else {
                data = new Intent("android.intent.action.VIEW").setDataAndType(fileUri, "application/pdf").setFlags(1073741825);
            }
            Intrinsics.checkNotNull(data);
            try {
                if (data.resolveActivity(context.getPackageManager()) != null) {
                    if (context instanceof MfAbsPinActivity) {
                        MfAbsPinActivity.skipPasscodeOnResume$default((MfAbsPinActivity) context, 0L, 1, null);
                    }
                    context.startActivity(data);
                }
            } catch (Exception unused) {
                MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12995getAlertErrorActivityNotFoundStoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.core.utils.CommonUtils$Companion$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        CommonUtils.Companion.startActivityPDF$lambda$2(context, dialogInterface, i);
                    }
                }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void startActivityPDF$lambda$2(Context context, DialogInterface dialogInterface, int i) {
            CommonUtils.INSTANCE.openPlayStoreSearch(context, "pdf reader");
        }

        public final void goToUpdateOSSetting(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                context.startActivity(new Intent("android.settings.SYSTEM_UPDATE_SETTINGS"));
            } catch (Exception unused) {
                startSettingsActivity(context);
            }
        }

        public final AlertDialog handleResetPassword(final Context context) {
            if (context == null) {
                return null;
            }
            final Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.APP_EMAIL");
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                return MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16924getResetPasswordRequestEmailSentAlertTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16923x4dc93f18(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12992getAlertActionOpenJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.core.utils.CommonUtils$Companion$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        CommonUtils.Companion.handleResetPassword$lambda$3(intent, context, dialogInterface, i);
                    }
                }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
            }
            return MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16924getResetPasswordRequestEmailSentAlertTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16922getResetPasswordRequestEmailSentAlertMessageNoOpenInboxJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void handleResetPassword$lambda$3(Intent intent, Context context, DialogInterface dialogInterface, int i) {
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            try {
                context.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
            }
        }

        public final void startActivityEmail(Context context, String emailAddress, String subject, String body) {
            Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(body, "body");
            if (context == null) {
                return;
            }
            try {
                context.startActivity(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.EMAIL", new String[]{emailAddress}).putExtra("android.intent.extra.SUBJECT", subject).putExtra("android.intent.extra.TEXT", body));
            } catch (Exception unused) {
                MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12997getAlertErrorCannotSendEmailTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12996getAlertErrorCannotSendEmailMessageJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, emailAddress)));
            }
        }

        private final void startActivityShare(Context context, String intentChooserTitle, String subject, String body, Intent receiverIntent) {
            if (context == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.SUBJECT", subject);
            intent.putExtra("android.intent.extra.TEXT", body);
            intent.setType("text/plain");
            if (context instanceof MfAbsPinActivity) {
                MfAbsPinActivity.skipPasscodeOnResume$default((MfAbsPinActivity) context, 0L, 1, null);
            }
            context.startActivity(Intent.createChooser(intent, intentChooserTitle, PendingIntent.getBroadcast(context, 0, receiverIntent, getPendingIntentFlags()).getIntentSender()));
        }

        public final void startActivityShareInvite(Context context, String intentChooserTitle, String subject, String body) {
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(body, "body");
            startActivityShare(context, intentChooserTitle, subject, body, new Intent(context, (Class<?>) InviteBroadcastReceiver.class));
        }

        public final void startActivityShareThirdPartyContributionsPaymentDetails(Context context, String intentChooserTitle, String subject, String body) {
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(body, "body");
            startActivityShare(context, intentChooserTitle, subject, body, new Intent(context, (Class<?>) JisaThirdPartyContributionsBroadcastReceiver.class));
        }

        private final int getPendingIntentFlags() {
            return Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        }

        public final void openPlayStoreDetail(Context context) {
            if (context == null) {
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format("http://play.google.com/store/apps/details?id=%s", Arrays.copyOf(new Object[]{context.getPackageName()}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                context.startActivity(intent.setData(Uri.parse(format)));
            } catch (Exception unused) {
                MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12994getAlertErrorActivityNotFoundJxLJQgU(), new MfSParam[0]));
            }
        }

        private final void openPlayStoreSearch(Context context, String keyword) {
            if (context == null) {
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format("http://play.google.com/store/search?q=%s&c=apps", Arrays.copyOf(new Object[]{keyword}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                context.startActivity(intent.setData(Uri.parse(format)));
            } catch (Exception unused) {
                MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12994getAlertErrorActivityNotFoundJxLJQgU(), new MfSParam[0]));
            }
        }

        public final CharSequence getAppName(Context context, String packageName) {
            PackageManager packageManager;
            if (packageName == null) {
                return "N.A.";
            }
            if (context == null || (packageManager = context.getPackageManager()) == null) {
                return "N.A.";
            }
            try {
                CharSequence applicationLabel = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0));
                Intrinsics.checkNotNullExpressionValue(applicationLabel, "getApplicationLabel(...)");
                return applicationLabel;
            } catch (PackageManager.NameNotFoundException unused) {
                return "N.A.";
            }
        }

        public final void showKeyboard(View view) {
            if (view == null) {
                return;
            }
            if (view instanceof EditText) {
                EditText editText = (EditText) view;
                editText.setSelection(editText.getText().length());
            }
            view.requestFocus();
            Object systemService = view.getContext().getApplicationContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(view, 1);
        }

        public final void showKeyboard(final View view, long delay) {
            if (view == null) {
                return;
            }
            if (view instanceof EditText) {
                EditText editText = (EditText) view;
                editText.setSelection(editText.getText().length());
            }
            view.postDelayed(new Runnable() { // from class: com.moneyfarm.core.utils.CommonUtils$Companion$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CommonUtils.Companion.showKeyboard$lambda$4(view);
                }
            }, delay);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showKeyboard$lambda$4(View view) {
            CommonUtils.INSTANCE.showKeyboard(view);
        }

        public final void closeKeyboard(View view) {
            if (view == null) {
                return;
            }
            Object systemService = view.getContext().getApplicationContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }

        public final void writeFile(File file, InputStream inputStream) {
            int read;
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            if (file == null) {
                return;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[1024];
                do {
                    read = inputStream.read(bArr);
                    if (read != -1) {
                        fileOutputStream.write(bArr, 0, read);
                    }
                } while (read != -1);
                inputStream.close();
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public final void download(Context context, String url, String filename) {
            Intrinsics.checkNotNullParameter(filename, "filename");
            if (context == null || url == null) {
                return;
            }
            Object systemService = context.getSystemService("download");
            DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
            if (downloadManager == null) {
                return;
            }
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
            String guessContentTypeFromName = URLConnection.guessContentTypeFromName(url);
            if (guessContentTypeFromName == null) {
                guessContentTypeFromName = URLConnection.guessContentTypeFromName(filename);
            }
            if (guessContentTypeFromName != null) {
                request.setMimeType(guessContentTypeFromName);
            }
            request.setNotificationVisibility(1);
            if (Build.VERSION.SDK_INT < 29) {
                request.setVisibleInDownloadsUi(true);
            }
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, getDownloadFilename(filename));
            Datamanager.INSTANCE.setHeaders(request);
            downloadManager.enqueue(request);
        }

        public final boolean equals(List<?> list1, List<?> list2) {
            Object[] array = list1 != null ? list1.toArray(new Object[0]) : null;
            Object[] array2 = list2 != null ? list2.toArray(new Object[0]) : null;
            if (array == null && array2 == null) {
                return true;
            }
            return (array == null || array2 == null || !Arrays.equals(array, array2)) ? false : true;
        }

        private final String getDownloadFilename(String filename) {
            return "Moneyfarm-" + filename;
        }

        public final File getPublicDownloadsDirFile(Context context, String filename) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filename, "filename");
            return new File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), getDownloadFilename(filename));
        }

        public final String getTransferInPdfFileName(String reference, TransferInType type) {
            Intrinsics.checkNotNullParameter(reference, "reference");
            Intrinsics.checkNotNullParameter(type, "type");
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == 1) {
                return "ISATransferPaperwork_" + reference + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return "PensionTransferPaperwork_" + reference + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION;
        }

        public static /* synthetic */ void copyToClipboard$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = str;
            }
            companion.copyToClipboard(context, str, str2);
        }

        public final void copyToClipboard(Context context, String text, String label) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(label, "label");
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(label, text));
        }

        public final void startUrlCustomTab(Context context, String url, boolean showTitle, boolean showSharing, boolean skipPasscodeOnResume, long skipPasscodeExtraTimeMillis) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            startUriCustomTab(context, Uri.parse(url), showTitle, showSharing, skipPasscodeOnResume, skipPasscodeExtraTimeMillis);
        }
    }
}
