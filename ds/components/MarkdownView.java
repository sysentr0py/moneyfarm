package com.moneyfarm.ds.components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.BulletSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.common.net.HttpHeaders;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.utils.InternalLinkMovementMethod;
import io.noties.markwon.Markwon;
import io.noties.markwon.ext.strikethrough.StrikethroughPlugin;
import io.noties.markwon.movement.MovementMethodPlugin;
import io.sentry.Session;
import io.sentry.protocol.Message;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* compiled from: MarkdownView.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u0013789:;<=>?@ABCDEFGHIB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0002J=\u0010$\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00042+\u0010&\u001a'\u0012#\u0012!\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0'H\u0002JE\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2'\b\u0002\u0010&\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nJ#\u0010-\u001a\u00020)2\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u00100J\u0017\u00101\u001a\u00020)2\n\b\u0003\u00102\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u00103J\u0017\u00104\u001a\u00020)2\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u00103J\u0017\u00106\u001a\u00020)2\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u00103R-\u0010\t\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!¨\u0006J"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView;", "Landroid/widget/LinearLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mCustomLinkHandler", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "getCustomLinkHandler", "markwon", "Lio/noties/markwon/Markwon;", "getMarkwon$annotations", "()V", "getMarkwon", "()Lio/noties/markwon/Markwon;", "mText", "mTextStyle", "", "mTextColorRes", "mAlertTextStyle", "mFooterNoteTextColorRes", "mLinkColorRes", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "getBuilder", "Lio/noties/markwon/Markwon$Builder;", "customLinkHandler", "Lkotlin/Function0;", "setText", "", "text", "markdownEntryProvider", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntryProvider;", "setTextColorRes", "textColorRes", "footerNoteTextColorRes", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "setLinkColorRes", "linkColorRes", "(Ljava/lang/Integer;)V", "setTextStyle", "textStyle", "setAlertTextStyle", "Companion", "EntryParam", "MarkdownEntry", "MarkdownText", "MarkdownHeading", "CustomMarkdownHeading", "MarkdownH2", "MarkdownH3", "MarkdownH4", "MarkdownParagraph", "MarkdownList", "MarkdownFooterNote", "MarkdownImage", "MarkdownLink", "MarkdownAlert", "MarkdownSeparator", "MarkdownEntryProvider", "ListItemSpan", "HeadingHighlightStyleSpan", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarkdownView extends LinearLayout implements KoinComponent {
    private static final String ALERT = "> ";
    private static final String FOOT_NOTE = "```";
    private static final String H2 = "## ";
    private static final String H3 = "### ";
    private static final String H4 = "#### ";
    private static final char HEADING = '#';
    private static final String SEPARATOR = "---";
    private static final String UNORDERED_LIST = "- ";
    private int mAlertTextStyle;

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    private Function1<? super String, Boolean> mCustomLinkHandler;
    private int mFooterNoteTextColorRes;
    private int mLinkColorRes;
    private String mText;
    private int mTextColorRes;
    private int mTextStyle;
    private final Markwon markwon;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int DefaultTextStyle = R.style.Body1;
    private static final int DefaultTextColor = R.color.TextLabelRegular;
    private static final int DefaultAlertTextStyle = R.style.Body2;
    private static final int DefaultFooterNoteTextColor = R.color.TextLabelLight;
    private static final int DefaultLinkColor = R.color.AccentBaseSecondaryRegular;
    private static final Regex paramMatcher = new Regex("\\{\\?(.+)\\} ?");
    private static final Regex linkMatcher = new Regex("\\[(.*?)\\]\\((.*?)\\)");
    private static final Regex linkTitleMatcher = new Regex("\\[(.*?)\\]");
    private static final Regex linkUrlMatcher = new Regex("\\((.*?)\\)");
    private static final Regex imageMatcher = new Regex("!\\[(.*?)\\]\\((.*?)\\)");
    private static final Regex imageUrlMatcher = new Regex("\\((.*?)\\)");

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarkdownView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void getMarkwon$annotations() {
    }

    public /* synthetic */ MarkdownView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MarkdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        Markwon build = getBuilder(context, new MarkdownView$markwon$1(this)).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        this.markwon = build;
        this.mTextStyle = DefaultTextStyle;
        this.mTextColorRes = DefaultTextColor;
        this.mAlertTextStyle = DefaultAlertTextStyle;
        this.mFooterNoteTextColorRes = DefaultFooterNoteTextColor;
        this.mLinkColorRes = DefaultLinkColor;
        final MarkdownView markdownView = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.ds.components.MarkdownView$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier2, function0);
            }
        });
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010!\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010#\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010$\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010%\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010&\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010'\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010(\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010)\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010*\u001a\u00020\"*\u00020\u0018H\u0002J\f\u0010+\u001a\u00020\"*\u00020\u0018H\u0002JP\u0010,\u001a\u00020-2\n\u0010.\u001a\u00060/j\u0002`02\u0006\u00101\u001a\u00020\u00182\f\u00102\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00105\u001a\u0002062\b\b\u0001\u00107\u001a\u00020\u00052\b\b\u0001\u00108\u001a\u00020\u00052\b\b\u0001\u00109\u001a\u00020\u0005H\u0002JR\u0010:\u001a\u00020-2\n\u0010.\u001a\u00060/j\u0002`02\f\u00102\u001a\b\u0012\u0004\u0012\u000204032\b\u0010;\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u0002062\b\b\u0001\u00107\u001a\u00020\u00052\b\b\u0001\u00108\u001a\u00020\u00052\b\b\u0001\u00109\u001a\u00020\u0005H\u0002JX\u0010<\u001a\b\u0012\u0004\u0012\u0002040=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u00182\u0006\u00105\u001a\u0002062\b\b\u0003\u00107\u001a\u00020\u00052\b\b\u0003\u00108\u001a\u00020\u00052\b\b\u0003\u00109\u001a\u00020\u00052\b\b\u0003\u0010C\u001a\u00020\u0005H\u0007R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$Companion;", "", "<init>", "()V", "DefaultTextStyle", "", "getDefaultTextStyle", "()I", "DefaultTextColor", "getDefaultTextColor", "DefaultAlertTextStyle", "getDefaultAlertTextStyle", "DefaultFooterNoteTextColor", "getDefaultFooterNoteTextColor", "DefaultLinkColor", "getDefaultLinkColor", "paramMatcher", "Lkotlin/text/Regex;", "linkMatcher", "linkTitleMatcher", "linkUrlMatcher", "imageMatcher", "imageUrlMatcher", "ALERT", "", "FOOT_NOTE", "HEADING", "", "H2", "H3", "H4", "UNORDERED_LIST", "SEPARATOR", "isAlert", "", "isFooterNote", "isHeading", "isH2", "isH3", "isH4", "isImage", "isLink", "isUnorderedList", "isSeparator", "appendLine", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "line", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntry;", "markdownEntryProvider", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntryProvider;", "textStyle", "textColorRes", "alertTextStyle", "addMarkdownEntry", "entry", "buildMarkdown", "", "context", "Landroid/content/Context;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "text", "footerNoteTextColorRes", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getDefaultTextStyle() {
            return MarkdownView.DefaultTextStyle;
        }

        public final int getDefaultTextColor() {
            return MarkdownView.DefaultTextColor;
        }

        public final int getDefaultAlertTextStyle() {
            return MarkdownView.DefaultAlertTextStyle;
        }

        public final int getDefaultFooterNoteTextColor() {
            return MarkdownView.DefaultFooterNoteTextColor;
        }

        public final int getDefaultLinkColor() {
            return MarkdownView.DefaultLinkColor;
        }

        private final boolean isAlert(String str) {
            return StringsKt.startsWith$default(str, MarkdownView.ALERT, false, 2, (Object) null);
        }

        private final boolean isFooterNote(String str) {
            return StringsKt.startsWith$default(str, MarkdownView.FOOT_NOTE, false, 2, (Object) null);
        }

        private final boolean isHeading(String str) {
            String str2;
            String str3 = str;
            if (StringsKt.startsWith$default((CharSequence) str3, MarkdownView.HEADING, false, 2, (Object) null) && (str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) str3, new String[]{StringUtils.SPACE}, false, 0, 6, (Object) null))) != null) {
                String str4 = str2;
                for (int i = 0; i < str4.length(); i++) {
                    if (str4.charAt(i) == '#') {
                    }
                }
                return true;
            }
            return false;
        }

        private final boolean isH2(String str) {
            return StringsKt.startsWith$default(str, MarkdownView.H2, false, 2, (Object) null);
        }

        private final boolean isH3(String str) {
            return StringsKt.startsWith$default(str, MarkdownView.H3, false, 2, (Object) null);
        }

        private final boolean isH4(String str) {
            return StringsKt.startsWith$default(str, MarkdownView.H4, false, 2, (Object) null);
        }

        private final boolean isImage(String str) {
            return MarkdownView.imageMatcher.matches(str);
        }

        private final boolean isLink(String str) {
            return MarkdownView.linkMatcher.matches(str);
        }

        private final boolean isUnorderedList(String str) {
            return StringsKt.startsWith$default(str, MarkdownView.UNORDERED_LIST, false, 2, (Object) null);
        }

        private final boolean isSeparator(String str) {
            return Intrinsics.areEqual(str, MarkdownView.SEPARATOR);
        }

        private static final void appendLine$append(StringBuilder sb, String str) {
            if (sb.length() > 0) {
                sb.append(StringUtils.LF);
            }
            sb.append(str);
        }

        private final void appendLine(StringBuilder sb, String line, List<MarkdownEntry> r11, MarkdownEntryProvider markdownEntryProvider, int textStyle, int textColorRes, int alertTextStyle) {
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            if (isAlert(sb2) && (isAlert(line) || (StringsKt.endsWith$default(sb2, "  ", false, 2, (Object) null) && !isUnorderedList(line)))) {
                appendLine$append(sb, StringsKt.removePrefix(line, (CharSequence) MarkdownView.ALERT));
                return;
            }
            if (isUnorderedList(sb2) && (isUnorderedList(line) || (StringsKt.endsWith$default(sb2, "  ", false, 2, (Object) null) && !isAlert(line)))) {
                appendLine$append(sb, line);
                return;
            }
            if (!isAlert(sb2) && !isAlert(line) && !isUnorderedList(sb2) && !isUnorderedList(line)) {
                appendLine$append(sb, line);
            } else {
                addMarkdownEntry(sb, r11, null, markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                sb.append(line);
            }
        }

        private final void addMarkdownEntry(StringBuilder sb, List<MarkdownEntry> r5, MarkdownEntry entry, MarkdownEntryProvider markdownEntryProvider, int textStyle, int textColorRes, int alertTextStyle) {
            if (sb.length() > 0) {
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                if (isAlert(sb2)) {
                    String sb3 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                    r5.add(markdownEntryProvider.providesMarkdownAlert(sb3, alertTextStyle));
                } else if (isUnorderedList(sb2)) {
                    String sb4 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
                    r5.add(markdownEntryProvider.providesMarkdownList(sb4, textStyle, Integer.valueOf(textColorRes)));
                } else {
                    String sb5 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
                    r5.add(markdownEntryProvider.providesMarkdownParagraph(sb5, textStyle, Integer.valueOf(textColorRes)));
                }
                StringsKt.clear(sb);
            }
            if (entry != null) {
                r5.add(entry);
            }
        }

        public final List<MarkdownEntry> buildMarkdown(Context context, AppRouter appRouter, String text, MarkdownEntryProvider markdownEntryProvider, int textStyle, int textColorRes, int alertTextStyle, int footerNoteTextColorRes) {
            Sequence<String> lineSequence;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appRouter, "appRouter");
            Intrinsics.checkNotNullParameter(markdownEntryProvider, "markdownEntryProvider");
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            if (text != null && (lineSequence = StringsKt.lineSequence(text)) != null) {
                for (String str : lineSequence) {
                    if (MarkdownView.INSTANCE.isHeading(str)) {
                        if (MarkdownView.INSTANCE.isH2(str)) {
                            MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, markdownEntryProvider.providesMarkdownH2(str, Integer.valueOf(textColorRes)), markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                        } else if (MarkdownView.INSTANCE.isH3(str)) {
                            MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, markdownEntryProvider.providesMarkdownH3(str, Integer.valueOf(textColorRes)), markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                        } else if (MarkdownView.INSTANCE.isH4(str)) {
                            MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, markdownEntryProvider.providesMarkdownH4(str, Integer.valueOf(textColorRes)), markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                        }
                    } else if (MarkdownView.INSTANCE.isFooterNote(str)) {
                        MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, markdownEntryProvider.providesMarkdownFooterNote(str, Integer.valueOf(footerNoteTextColorRes)), markdownEntryProvider, textStyle, footerNoteTextColorRes, alertTextStyle);
                    } else if (MarkdownView.INSTANCE.isImage(str)) {
                        MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, markdownEntryProvider.providesMarkdownImage(context, str), markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                    } else if (MarkdownView.INSTANCE.isLink(str)) {
                        MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, markdownEntryProvider.providesMarkdownLink(appRouter, str, Integer.valueOf(textColorRes)), markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                    } else if (MarkdownView.INSTANCE.isSeparator(str)) {
                        MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, markdownEntryProvider.providesMarkdownSeparator(), markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                    } else {
                        ArrayList arrayList2 = arrayList;
                        MarkdownView.INSTANCE.appendLine(sb, str, arrayList2, markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
                        arrayList = arrayList2;
                    }
                }
            }
            MarkdownView.INSTANCE.addMarkdownEntry(sb, arrayList, null, markdownEntryProvider, textStyle, textColorRes, alertTextStyle);
            return arrayList;
        }
    }

    public final Function1<String, Boolean> getCustomLinkHandler() {
        return this.mCustomLinkHandler;
    }

    public final Markwon getMarkwon() {
        return this.markwon;
    }

    public final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    public final Markwon.Builder getBuilder(final Context context, final Function0<? extends Function1<? super String, Boolean>> customLinkHandler) {
        Markwon.Builder usePlugin = Markwon.builder(context).usePlugin(StrikethroughPlugin.create()).usePlugin(MovementMethodPlugin.create(new InternalLinkMovementMethod(new InternalLinkMovementMethod.OnLinkClickedListener() { // from class: com.moneyfarm.ds.components.MarkdownView$getBuilder$1
            @Override // com.moneyfarm.ds.utils.InternalLinkMovementMethod.OnLinkClickedListener
            public boolean onLinkClicked(String url) {
                AppRouter mAppRouter;
                AppRouter mAppRouter2;
                if (url != null) {
                    mAppRouter = MarkdownView.this.getMAppRouter();
                    if (AppRouter.canHandleDeepLink$default(mAppRouter, url, false, 2, null)) {
                        mAppRouter2 = MarkdownView.this.getMAppRouter();
                        Context context2 = context;
                        return AppRouter.handleUri$default(mAppRouter2, context2 instanceof FragmentActivity ? (FragmentActivity) context2 : null, Uri.parse(url), false, false, 12, null);
                    }
                }
                Function1<String, Boolean> invoke = customLinkHandler.invoke();
                if (invoke != null) {
                    return invoke.invoke(url).booleanValue();
                }
                return false;
            }
        }))).usePlugin(new MarkdownView$getBuilder$2(context, this));
        Intrinsics.checkNotNullExpressionValue(usePlugin, "usePlugin(...)");
        return usePlugin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setText$default(MarkdownView markdownView, String str, MarkdownEntryProvider markdownEntryProvider, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            markdownEntryProvider = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        markdownView.setText(str, markdownEntryProvider, function1);
    }

    public final void setText(String text, MarkdownEntryProvider markdownEntryProvider, Function1<? super String, Boolean> customLinkHandler) {
        View childAt;
        this.mText = text;
        this.mCustomLinkHandler = customLinkHandler;
        removeAllViews();
        Companion companion = INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AppRouter mAppRouter = getMAppRouter();
        String obj = text != null ? StringsKt.trim((CharSequence) text).toString() : null;
        if (markdownEntryProvider == null) {
            markdownEntryProvider = new MarkdownEntryProvider() { // from class: com.moneyfarm.ds.components.MarkdownView$setText$1
                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public int providesHighlightedTextColorRes() {
                    return super.providesHighlightedTextColorRes();
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownEntry providesMarkdownAlert(String str, int i) {
                    return super.providesMarkdownAlert(str, i);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownText providesMarkdownFooterNote(String str, Integer num) {
                    return super.providesMarkdownFooterNote(str, num);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownText providesMarkdownH2(String str, Integer num) {
                    return super.providesMarkdownH2(str, num);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownText providesMarkdownH3(String str, Integer num) {
                    return super.providesMarkdownH3(str, num);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownText providesMarkdownH4(String str, Integer num) {
                    return super.providesMarkdownH4(str, num);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownEntry providesMarkdownImage(Context context2, String str) {
                    return super.providesMarkdownImage(context2, str);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownText providesMarkdownLink(AppRouter appRouter, String str, Integer num) {
                    return super.providesMarkdownLink(appRouter, str, num);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownText providesMarkdownList(String str, int i, Integer num) {
                    return super.providesMarkdownList(str, i, num);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownText providesMarkdownParagraph(String str, int i, Integer num) {
                    return super.providesMarkdownParagraph(str, i, num);
                }

                @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntryProvider
                public MarkdownView.MarkdownEntry providesMarkdownSeparator() {
                    return super.providesMarkdownSeparator();
                }
            };
        }
        for (MarkdownEntry markdownEntry : companion.buildMarkdown(context, mAppRouter, obj, markdownEntryProvider, this.mTextStyle, this.mTextColorRes, this.mAlertTextStyle, this.mFooterNoteTextColorRes)) {
            View render = markdownEntry.render(this, this.markwon);
            addView(render);
            markdownEntry.afterRender(render);
        }
        if (getChildCount() <= 0 || (childAt = getChildAt(getChildCount() - 1)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = 0;
        }
    }

    public static /* synthetic */ void setTextColorRes$default(MarkdownView markdownView, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        markdownView.setTextColorRes(num, num2);
    }

    public final void setTextColorRes(Integer textColorRes, Integer footerNoteTextColorRes) {
        if (textColorRes != null) {
            this.mTextColorRes = textColorRes.intValue();
        }
        if (footerNoteTextColorRes != null) {
            this.mFooterNoteTextColorRes = footerNoteTextColorRes.intValue();
        }
        setText$default(this, this.mText, null, null, 6, null);
    }

    public static /* synthetic */ void setLinkColorRes$default(MarkdownView markdownView, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        markdownView.setLinkColorRes(num);
    }

    public final void setLinkColorRes(Integer linkColorRes) {
        if (linkColorRes != null) {
            this.mLinkColorRes = linkColorRes.intValue();
        }
        setText$default(this, this.mText, null, null, 6, null);
    }

    public static /* synthetic */ void setTextStyle$default(MarkdownView markdownView, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        markdownView.setTextStyle(num);
    }

    public final void setTextStyle(Integer textStyle) {
        if (textStyle != null) {
            this.mTextStyle = textStyle.intValue();
        }
        setText$default(this, this.mText, null, null, 6, null);
    }

    public static /* synthetic */ void setAlertTextStyle$default(MarkdownView markdownView, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        markdownView.setAlertTextStyle(num);
    }

    public final void setAlertTextStyle(Integer textStyle) {
        if (textStyle != null) {
            this.mAlertTextStyle = textStyle.intValue();
        }
        setText$default(this, this.mText, null, null, 6, null);
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$EntryParam;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "TickMark", "CrossMark", "Biscotto", "Error", HttpHeaders.WARNING, "Info", "Success", "Tip", "Companion", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EntryParam extends Enum<EntryParam> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EntryParam[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final String key;
        public static final EntryParam TickMark = new EntryParam("TickMark", 0, "tickmark");
        public static final EntryParam CrossMark = new EntryParam("CrossMark", 1, "crossmark");
        public static final EntryParam Biscotto = new EntryParam("Biscotto", 2, "biscotto");
        public static final EntryParam Error = new EntryParam("Error", 3, "error");
        public static final EntryParam Warning = new EntryParam(HttpHeaders.WARNING, 4, "warning");
        public static final EntryParam Info = new EntryParam("Info", 5, "info");
        public static final EntryParam Success = new EntryParam("Success", 6, "success");
        public static final EntryParam Tip = new EntryParam("Tip", 7, "tip");

        private static final /* synthetic */ EntryParam[] $values() {
            return new EntryParam[]{TickMark, CrossMark, Biscotto, Error, Warning, Info, Success, Tip};
        }

        public static EnumEntries<EntryParam> getEntries() {
            return $ENTRIES;
        }

        public static EntryParam valueOf(String str) {
            return (EntryParam) Enum.valueOf(EntryParam.class, str);
        }

        public static EntryParam[] values() {
            return (EntryParam[]) $VALUES.clone();
        }

        private EntryParam(String str, int i, String str2) {
            super(str, i);
            this.key = str2;
        }

        public final String getKey() {
            return this.key;
        }

        static {
            EntryParam[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
        }

        /* compiled from: MarkdownView.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$EntryParam$Companion;", "", "<init>", "()V", "getByKey", "Lcom/moneyfarm/ds/components/MarkdownView$EntryParam;", "key", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final EntryParam getByKey(String key) {
                Object obj;
                Intrinsics.checkNotNullParameter(key, "key");
                Iterator<E> it = EntryParam.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((EntryParam) obj).getKey(), key)) {
                        break;
                    }
                }
                return (EntryParam) obj;
            }
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntry;", "", "rawText", "", "textColorRes", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getTextColorRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", Message.JsonKeys.PARAMS, "", "Lcom/moneyfarm/ds/components/MarkdownView$EntryParam;", "getParams", "()Ljava/util/List;", "text", "getText", "()Ljava/lang/String;", "render", "Landroid/view/View;", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "markwon", "Lio/noties/markwon/Markwon;", "afterRender", "", "view", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class MarkdownEntry {
        public static final int $stable = 8;
        private final List<EntryParam> params;
        private final String text;
        private final Integer textColorRes;

        public void afterRender(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public abstract View render(MarkdownView parent, Markwon markwon);

        public MarkdownEntry(String rawText, Integer num) {
            ArrayList emptyList;
            MatchGroupCollection groups;
            MatchGroup matchGroup;
            String value;
            List split$default;
            Intrinsics.checkNotNullParameter(rawText, "rawText");
            this.textColorRes = num;
            String str = rawText;
            MatchResult find$default = Regex.find$default(MarkdownView.paramMatcher, str, 0, 2, null);
            if (find$default == null || (groups = find$default.getGroups()) == null || (matchGroup = groups.get(1)) == null || (value = matchGroup.getValue()) == null || (split$default = StringsKt.split$default((CharSequence) value, new String[]{"|"}, false, 0, 6, (Object) null)) == null) {
                emptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = split$default.iterator();
                while (it.hasNext()) {
                    EntryParam byKey = EntryParam.INSTANCE.getByKey((String) it.next());
                    if (byKey != null) {
                        arrayList.add(byKey);
                    }
                }
                emptyList = arrayList;
            }
            this.params = emptyList;
            String replace = MarkdownView.paramMatcher.replace(str, "");
            if (StringsKt.startsWith$default(replace, "- \n", false, 2, (Object) null)) {
                replace = StringsKt.replaceFirst$default(replace, "- \n", "", false, 4, (Object) null);
            } else if (StringsKt.startsWith$default(replace, StringUtils.LF, false, 2, (Object) null)) {
                replace = StringsKt.replaceFirst$default(replace, StringUtils.LF, "", false, 4, (Object) null);
            }
            this.text = replace;
        }

        public /* synthetic */ MarkdownEntry(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num);
        }

        public final Integer getTextColorRes() {
            return this.textColorRes;
        }

        public final List<EntryParam> getParams() {
            return this.params;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H$J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0004R\u0012\u0010\b\u001a\u00020\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntry;", "text", "", "textColorRes", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "layoutRes", "getLayoutRes", "()I", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "beforeSetText", "render", "Landroid/view/View;", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "checkText", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class MarkdownText extends MarkdownEntry {
        public static final int $stable = 8;

        protected abstract int getLayoutRes();

        protected abstract void setText(TextView view, Markwon markwon);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownText(String text, Integer num) {
            super(text, num);
            Intrinsics.checkNotNullParameter(text, "text");
        }

        public /* synthetic */ MarkdownText(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num);
        }

        protected void beforeSetText(TextView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Integer textColorRes = getTextColorRes();
            if (textColorRes != null) {
                DSExtensionsKt.setTextColorRes(view, textColorRes.intValue());
            }
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public View render(MarkdownView parent, Markwon markwon) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            View inflate = LayoutInflater.from(parent.getContext()).inflate(getLayoutRes(), (ViewGroup) parent, false);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) inflate;
            textView.setGravity(parent.getGravity());
            beforeSetText(textView);
            setText(textView, markwon);
            return textView;
        }

        protected final void checkText(TextView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (MarkdownView.linkMatcher.containsMatchIn(getText())) {
                return;
            }
            view.setMovementMethod(null);
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0007\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownHeading;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "text", "", "textColorRes", "", "highlightedTextColorRes", "style", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;II)V", "getHighlightedTextColorRes", "()I", "layoutRes", "getLayoutRes", "beforeSetText", "", "view", "Landroid/widget/TextView;", "render", "Landroid/view/View;", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "markwon", "Lio/noties/markwon/Markwon;", "afterRender", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class MarkdownHeading extends MarkdownText {
        public static final int $stable = 8;
        private final int highlightedTextColorRes;
        private final int layoutRes;
        private final int style;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownHeading(String text, Integer num, int i, int i2) {
            super(text, num);
            Intrinsics.checkNotNullParameter(text, "text");
            this.highlightedTextColorRes = i;
            this.style = i2;
            this.layoutRes = R.layout.ui_component_markdown_heading;
        }

        public /* synthetic */ MarkdownHeading(String str, Integer num, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? null : num, i, i2);
        }

        public final int getHighlightedTextColorRes() {
            return this.highlightedTextColorRes;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected int getLayoutRes() {
            return this.layoutRes;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void beforeSetText(TextView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.beforeSetText(view);
            DSExtensionsKt.setTextStyle(view, Integer.valueOf(this.style));
            Integer textColorRes = getTextColorRes();
            if (textColorRes != null) {
                DSExtensionsKt.setTextColorRes(view, textColorRes.intValue());
            }
            DSExtensionsKt.setMarginsStyle(view, Integer.valueOf(this.style));
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText, com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public View render(MarkdownView parent, Markwon markwon) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Markwon build = parent.getBuilder(context, new MarkdownView$MarkdownHeading$render$1(parent)).usePlugin(new MarkdownView$MarkdownHeading$render$2(parent, this)).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return super.render(parent, build);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public void afterRender(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (view instanceof TextView) {
                checkText((TextView) view);
            }
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$CustomMarkdownHeading;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownHeading;", "text", "", "textColorRes", "", "highlightedTextColorRes", "markdownTextStyle", "markdownKeyToDrop", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/String;)V", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CustomMarkdownHeading extends MarkdownHeading {
        public static final int $stable = 8;
        private final String markdownKeyToDrop;

        public /* synthetic */ CustomMarkdownHeading(String str, Integer num, int i, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? null : num, i, i2, str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomMarkdownHeading(String text, Integer num, int i, int i2, String markdownKeyToDrop) {
            super(text, num, i, i2);
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(markdownKeyToDrop, "markdownKeyToDrop");
            this.markdownKeyToDrop = markdownKeyToDrop;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            markwon.setMarkdown(view, StringsKt.replace$default(getText(), this.markdownKeyToDrop, "", false, 4, (Object) null));
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownH2;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownHeading;", "text", "", "textColorRes", "", "highlightedTextColorRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;I)V", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownH2 extends MarkdownHeading {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownH2(String text, Integer num, int i) {
            super(text, num, i, R.style.MarkdownH2);
            Intrinsics.checkNotNullParameter(text, "text");
        }

        public /* synthetic */ MarkdownH2(String str, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : num, i);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            markwon.setMarkdown(view, StringsKt.replace$default(getText(), MarkdownView.H2, "", false, 4, (Object) null));
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownH3;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownHeading;", "text", "", "textColorRes", "", "highlightedTextColorRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;I)V", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownH3 extends MarkdownHeading {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownH3(String text, Integer num, int i) {
            super(text, num, i, R.style.MarkdownH3);
            Intrinsics.checkNotNullParameter(text, "text");
        }

        public /* synthetic */ MarkdownH3(String str, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : num, i);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            markwon.setMarkdown(view, StringsKt.replace$default(getText(), MarkdownView.H3, "", false, 4, (Object) null));
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownH4;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownHeading;", "text", "", "textColorRes", "", "highlightedTextColorRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;I)V", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownH4 extends MarkdownHeading {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownH4(String text, Integer num, int i) {
            super(text, num, i, R.style.MarkdownH4);
            Intrinsics.checkNotNullParameter(text, "text");
        }

        public /* synthetic */ MarkdownH4(String str, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : num, i);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            markwon.setMarkdown(view, StringsKt.replace$default(getText(), MarkdownView.H4, "", false, 4, (Object) null));
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0013H\u0016R\u0010\u0010\u0004\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownParagraph;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "text", "", "style", "", "textColorRes", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "layoutRes", "getLayoutRes", "()I", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "afterRender", "Landroid/view/View;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownParagraph extends MarkdownText {
        public static final int $stable = 8;
        private final int layoutRes;
        private final int style;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownParagraph(String text, int i, Integer num) {
            super(text, num);
            Intrinsics.checkNotNullParameter(text, "text");
            this.style = i;
            this.layoutRes = R.layout.ui_component_markdown_paragraph;
        }

        public /* synthetic */ MarkdownParagraph(String str, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? null : num);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected int getLayoutRes() {
            return this.layoutRes;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            DSExtensionsKt.setTextStyle(view, Integer.valueOf(this.style));
            Integer textColorRes = getTextColorRes();
            if (textColorRes != null) {
                DSExtensionsKt.setTextColorRes(view, textColorRes.intValue());
            }
            markwon.setMarkdown(view, getText());
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public void afterRender(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (view instanceof TextView) {
                checkText((TextView) view);
            }
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownList;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "text", "", "style", "", "textColorRes", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "layoutRes", "getLayoutRes", "()I", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "afterRender", "Landroid/view/View;", "illustrationAndColourRes", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/components/models/Illustration;", "getIllustrationAndColourRes", "()Lkotlin/Pair;", "render", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownList extends MarkdownText {
        public static final int $stable = 8;
        private final Pair<Illustration, Integer> illustrationAndColourRes;
        private final int layoutRes;
        private final int style;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownList(String text, int i, Integer num) {
            super(text, num);
            Pair<Illustration, Integer> pair;
            Intrinsics.checkNotNullParameter(text, "text");
            this.style = i;
            this.layoutRes = R.layout.ui_component_markdown_list;
            if (getParams().contains(EntryParam.TickMark)) {
                pair = TuplesKt.to(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"))), Integer.valueOf(R.color.InterfaceFeedbackPositiveStrong));
            } else if (getParams().contains(EntryParam.CrossMark)) {
                pair = TuplesKt.to(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("cancel-01"))), Integer.valueOf(R.color.InterfaceFeedbackNegativeStrong));
            } else if (getParams().contains(EntryParam.Biscotto)) {
                pair = TuplesKt.to(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.ic_markdown_list_item_biscotto)), null);
            } else {
                pair = TuplesKt.to(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.ic_markdown_list_item_dot)), null);
            }
            this.illustrationAndColourRes = pair;
        }

        public /* synthetic */ MarkdownList(String str, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? null : num);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected int getLayoutRes() {
            return this.layoutRes;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            DSExtensionsKt.setTextStyle(view, Integer.valueOf(this.style));
            Integer textColorRes = getTextColorRes();
            if (textColorRes != null) {
                DSExtensionsKt.setTextColorRes(view, textColorRes.intValue());
            }
            markwon.setMarkdown(view, getText());
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public void afterRender(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (view instanceof TextView) {
                checkText((TextView) view);
            }
        }

        public final Pair<Illustration, Integer> getIllustrationAndColourRes() {
            return this.illustrationAndColourRes;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText, com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public View render(MarkdownView parent, Markwon markwon) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Markwon build = parent.getBuilder(context, new MarkdownView$MarkdownList$render$1(parent)).usePlugin(new MarkdownView$MarkdownList$render$2(this, parent)).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return super.render(parent, build);
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014R\u0014\u0010\b\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownFooterNote;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "text", "", "textColorRes", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "layoutRes", "getLayoutRes", "()I", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownFooterNote extends MarkdownText {
        public static final int $stable = 8;
        private final int layoutRes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownFooterNote(String text, Integer num) {
            super(text, num);
            Intrinsics.checkNotNullParameter(text, "text");
            this.layoutRes = R.layout.ui_component_markdown_footer_note;
        }

        public /* synthetic */ MarkdownFooterNote(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected int getLayoutRes() {
            return this.layoutRes;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            view.setText(StringsKt.replace$default(getText(), MarkdownView.FOOT_NOTE, "", false, 4, (Object) null));
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownImage;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntry;", "context", "Landroid/content/Context;", "text", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "url", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "gravity", "", "getGravity", "()I", "setGravity", "(I)V", "isDark", "", "mode", "render", "Landroid/view/View;", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownImage extends MarkdownEntry {
        public static final int $stable = 8;
        private int gravity;
        private String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownImage(Context context, String text) {
            super(text, null, 2, null);
            MatchGroupCollection groups;
            MatchGroup matchGroup;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            int i = 17;
            this.gravity = 17;
            MatchResult find$default = Regex.find$default(MarkdownView.imageUrlMatcher, text, 0, 2, null);
            String value = (find$default == null || (groups = find$default.getGroups()) == null || (matchGroup = groups.get(1)) == null) ? null : matchGroup.getValue();
            if (value == null || !StringsKt.startsWith$default(value, "assets-cdn:", false, 2, (Object) null)) {
                return;
            }
            this.url = "https://assets-cdn.moneyfarm.com/images/mobile-" + mode(context) + StringsKt.substringBefore$default(StringsKt.substringAfter$default(value, "assets-cdn:", (String) null, 2, (Object) null), "|", (String) null, 2, (Object) null);
            String substringAfter$default = StringsKt.substringAfter$default(value, "|", (String) null, 2, (Object) null);
            if (Intrinsics.areEqual(substringAfter$default, RRWebVideoEvent.JsonKeys.LEFT)) {
                i = 3;
            } else if (Intrinsics.areEqual(substringAfter$default, "right")) {
                i = 5;
            }
            this.gravity = i;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setUrl(String str) {
            this.url = str;
        }

        public final int getGravity() {
            return this.gravity;
        }

        public final void setGravity(int i) {
            this.gravity = i;
        }

        private final boolean isDark(Context context) {
            return (context.getResources().getConfiguration().uiMode & 48) == 32;
        }

        private final String mode(Context context) {
            return isDark(context) ? "dark-" : "";
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public View render(MarkdownView parent, Markwon markwon) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ui_component_markdown_image, (ViewGroup) parent, false);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
            if (this.url == null) {
                constraintLayout.setVisibility(8);
            } else {
                View findViewById = constraintLayout.findViewById(R.id.image);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                View findViewById2 = constraintLayout.findViewById(R.id.imagePlaceholder);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                ImageView imageView = (ImageView) findViewById2;
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("image-01");
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                imageView.setImageDrawable(IconInterface.drawable$default(icon, context, Unicons.Common.InfoCircle.getSize(), 0, R.color.InterfaceNeutralLight, 4, null));
                DSExtensionsKt.setImageFromUrlAndHideIfEmpty((ImageView) findViewById, this.url, imageView, this.gravity, inflate);
            }
            return constraintLayout;
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0007X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownLink;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "text", "", "textColorRes", "", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;Ljava/lang/String;Ljava/lang/Integer;)V", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "layoutRes", "getLayoutRes", "()I", "setText", "", "view", "Landroid/widget/TextView;", "markwon", "Lio/noties/markwon/Markwon;", "render", "Landroid/view/View;", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "url", "internal", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownLink extends MarkdownText {
        public static final int $stable = 8;
        private final AppRouter appRouter;
        private final int layoutRes;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownLink(AppRouter appRouter, String text, Integer num) {
            super(text, num);
            MatchGroupCollection groups;
            MatchGroup matchGroup;
            Intrinsics.checkNotNullParameter(appRouter, "appRouter");
            Intrinsics.checkNotNullParameter(text, "text");
            this.appRouter = appRouter;
            this.layoutRes = R.layout.ui_component_markdown_link;
            String str = null;
            MatchResult find$default = Regex.find$default(MarkdownView.linkUrlMatcher, MarkdownView.linkTitleMatcher.replace(text, ""), 0, 2, null);
            if (find$default != null && (groups = find$default.getGroups()) != null && (matchGroup = groups.get(1)) != null) {
                str = matchGroup.getValue();
            }
            this.url = str;
        }

        public /* synthetic */ MarkdownLink(AppRouter appRouter, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(appRouter, str, (i & 4) != 0 ? null : num);
        }

        public final AppRouter getAppRouter() {
            return this.appRouter;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected int getLayoutRes() {
            return this.layoutRes;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText
        protected void setText(TextView view, Markwon markwon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            markwon.setMarkdown(view, getText());
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownText, com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public View render(MarkdownView parent, Markwon markwon) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            View render = super.render(parent, markwon);
            Intrinsics.checkNotNull(render, "null cannot be cast to non-null type com.moneyfarm.ds.components.LinkSimple");
            LinkSimple linkSimple = (LinkSimple) render;
            if (!internal()) {
                LinkSimple.setIcon$default(linkSimple, null, HugeIcons.INSTANCE.getIcon("link-square-02"), 12, 0, 9, null);
            }
            return linkSimple;
        }

        public final boolean internal() {
            String str = this.url;
            return str != null && AppRouter.canHandleDeepLink$default(this.appRouter, str, false, 2, null);
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownAlert;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntry;", "text", "", "style", "", "<init>", "(Ljava/lang/String;I)V", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "getType", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "render", "Landroid/view/View;", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownAlert extends MarkdownEntry {
        public static final int $stable = 8;
        private final int style;
        private final NotificationType type;

        /* compiled from: MarkdownView.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[EntryParam.values().length];
                try {
                    iArr[EntryParam.Error.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EntryParam.Warning.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EntryParam.Info.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EntryParam.Success.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EntryParam.Tip.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MarkdownAlert(String text, int i) {
            super(StringsKt.removePrefix(text, (CharSequence) MarkdownView.ALERT), null, 2, null);
            NotificationType.Error error;
            Intrinsics.checkNotNullParameter(text, "text");
            EntryParam entryParam = null;
            this.style = i;
            List<EntryParam> params = getParams();
            ListIterator<EntryParam> listIterator = params.listIterator(params.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                EntryParam previous = listIterator.previous();
                if (ArraysKt.contains(new EntryParam[]{EntryParam.Error, EntryParam.Warning, EntryParam.Info, EntryParam.Success, EntryParam.Tip}, previous)) {
                    entryParam = previous;
                    break;
                }
            }
            EntryParam entryParam2 = entryParam;
            int i2 = entryParam2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entryParam2.ordinal()];
            if (i2 == 1) {
                error = NotificationType.Error.INSTANCE;
            } else if (i2 == 2) {
                error = NotificationType.Warning.INSTANCE;
            } else if (i2 == 3) {
                error = NotificationType.Info.INSTANCE;
            } else if (i2 == 4) {
                error = NotificationType.Success.INSTANCE;
            } else if (i2 == 5) {
                error = NotificationType.Tip.INSTANCE;
            } else {
                error = NotificationType.Info.INSTANCE;
            }
            this.type = error;
        }

        public final NotificationType getType() {
            return this.type;
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public View render(MarkdownView parent, Markwon markwon) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ui_component_markdown_alert, (ViewGroup) parent, false);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.moneyfarm.ds.components.NotificationView");
            NotificationView notificationView = (NotificationView) inflate;
            NotificationView.setStyle$default(notificationView, this.type, false, false, 6, null);
            notificationView.setTitle(null);
            notificationView.setText(getText());
            notificationView.setTextStyle(Integer.valueOf(this.style));
            return notificationView;
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownSeparator;", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntry;", "<init>", "()V", "render", "Landroid/view/View;", "parent", "Lcom/moneyfarm/ds/components/MarkdownView;", "markwon", "Lio/noties/markwon/Markwon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MarkdownSeparator extends MarkdownEntry {
        public static final int $stable = 8;

        public MarkdownSeparator() {
            super(MarkdownView.SEPARATOR, null, 2, null);
        }

        @Override // com.moneyfarm.ds.components.MarkdownView.MarkdownEntry
        public View render(MarkdownView parent, Markwon markwon) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(markwon, "markwon");
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ui_component_markdown_separator, (ViewGroup) parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return inflate;
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0016J!\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0007H\u0016J!\u0010\r\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000bJ!\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000bJ!\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J)\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0016J+\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0018J+\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u001a\u001a\u00020\u0003H\u0016¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntryProvider;", "", "providesMarkdownAlert", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownEntry;", "line", "", "textStyle", "", "providesMarkdownFooterNote", "Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "textColorRes", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "providesHighlightedTextColorRes", "providesMarkdownH2", "providesMarkdownH3", "providesMarkdownH4", "providesMarkdownImage", "context", "Landroid/content/Context;", "providesMarkdownLink", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "(Lcom/moneyfarm/ds/delegators/AppRouter;Ljava/lang/String;Ljava/lang/Integer;)Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "providesMarkdownList", "(Ljava/lang/String;ILjava/lang/Integer;)Lcom/moneyfarm/ds/components/MarkdownView$MarkdownText;", "providesMarkdownParagraph", "providesMarkdownSeparator", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface MarkdownEntryProvider {

        /* compiled from: MarkdownView.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class DefaultImpls {
            @Deprecated
            public static MarkdownEntry providesMarkdownAlert(MarkdownEntryProvider markdownEntryProvider, String line, int i) {
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownAlert(line, i);
            }

            @Deprecated
            public static MarkdownText providesMarkdownFooterNote(MarkdownEntryProvider markdownEntryProvider, String line, Integer num) {
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownFooterNote(line, num);
            }

            @Deprecated
            public static int providesHighlightedTextColorRes(MarkdownEntryProvider markdownEntryProvider) {
                return MarkdownEntryProvider.super.providesHighlightedTextColorRes();
            }

            @Deprecated
            public static MarkdownText providesMarkdownH2(MarkdownEntryProvider markdownEntryProvider, String line, Integer num) {
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownH2(line, num);
            }

            @Deprecated
            public static MarkdownText providesMarkdownH3(MarkdownEntryProvider markdownEntryProvider, String line, Integer num) {
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownH3(line, num);
            }

            @Deprecated
            public static MarkdownText providesMarkdownH4(MarkdownEntryProvider markdownEntryProvider, String line, Integer num) {
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownH4(line, num);
            }

            @Deprecated
            public static MarkdownEntry providesMarkdownImage(MarkdownEntryProvider markdownEntryProvider, Context context, String line) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownImage(context, line);
            }

            @Deprecated
            public static MarkdownText providesMarkdownLink(MarkdownEntryProvider markdownEntryProvider, AppRouter appRouter, String line, Integer num) {
                Intrinsics.checkNotNullParameter(appRouter, "appRouter");
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownLink(appRouter, line, num);
            }

            @Deprecated
            public static MarkdownText providesMarkdownList(MarkdownEntryProvider markdownEntryProvider, String line, int i, Integer num) {
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownList(line, i, num);
            }

            @Deprecated
            public static MarkdownText providesMarkdownParagraph(MarkdownEntryProvider markdownEntryProvider, String line, int i, Integer num) {
                Intrinsics.checkNotNullParameter(line, "line");
                return MarkdownEntryProvider.super.providesMarkdownParagraph(line, i, num);
            }

            @Deprecated
            public static MarkdownEntry providesMarkdownSeparator(MarkdownEntryProvider markdownEntryProvider) {
                return MarkdownEntryProvider.super.providesMarkdownSeparator();
            }
        }

        default MarkdownEntry providesMarkdownAlert(String line, int textStyle) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownAlert(line, textStyle);
        }

        static /* synthetic */ MarkdownText providesMarkdownFooterNote$default(MarkdownEntryProvider markdownEntryProvider, String str, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesMarkdownFooterNote");
            }
            if ((i & 2) != 0) {
                num = null;
            }
            return markdownEntryProvider.providesMarkdownFooterNote(str, num);
        }

        default MarkdownText providesMarkdownFooterNote(String line, Integer textColorRes) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownFooterNote(line, textColorRes);
        }

        default int providesHighlightedTextColorRes() {
            return R.color.AccentTokenPrimaryRegular;
        }

        static /* synthetic */ MarkdownText providesMarkdownH2$default(MarkdownEntryProvider markdownEntryProvider, String str, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesMarkdownH2");
            }
            if ((i & 2) != 0) {
                num = null;
            }
            return markdownEntryProvider.providesMarkdownH2(str, num);
        }

        default MarkdownText providesMarkdownH2(String line, Integer textColorRes) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownH2(line, textColorRes, providesHighlightedTextColorRes());
        }

        static /* synthetic */ MarkdownText providesMarkdownH3$default(MarkdownEntryProvider markdownEntryProvider, String str, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesMarkdownH3");
            }
            if ((i & 2) != 0) {
                num = null;
            }
            return markdownEntryProvider.providesMarkdownH3(str, num);
        }

        default MarkdownText providesMarkdownH3(String line, Integer textColorRes) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownH3(line, textColorRes, providesHighlightedTextColorRes());
        }

        static /* synthetic */ MarkdownText providesMarkdownH4$default(MarkdownEntryProvider markdownEntryProvider, String str, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesMarkdownH4");
            }
            if ((i & 2) != 0) {
                num = null;
            }
            return markdownEntryProvider.providesMarkdownH4(str, num);
        }

        default MarkdownText providesMarkdownH4(String line, Integer textColorRes) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownH4(line, textColorRes, providesHighlightedTextColorRes());
        }

        default MarkdownEntry providesMarkdownImage(Context context, String line) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownImage(context, line);
        }

        static /* synthetic */ MarkdownText providesMarkdownLink$default(MarkdownEntryProvider markdownEntryProvider, AppRouter appRouter, String str, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesMarkdownLink");
            }
            if ((i & 4) != 0) {
                num = null;
            }
            return markdownEntryProvider.providesMarkdownLink(appRouter, str, num);
        }

        default MarkdownText providesMarkdownLink(AppRouter appRouter, String line, Integer textColorRes) {
            Intrinsics.checkNotNullParameter(appRouter, "appRouter");
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownLink(appRouter, line, textColorRes);
        }

        static /* synthetic */ MarkdownText providesMarkdownList$default(MarkdownEntryProvider markdownEntryProvider, String str, int i, Integer num, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesMarkdownList");
            }
            if ((i2 & 4) != 0) {
                num = null;
            }
            return markdownEntryProvider.providesMarkdownList(str, i, num);
        }

        default MarkdownText providesMarkdownList(String line, int textStyle, Integer textColorRes) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownList(line, textStyle, textColorRes);
        }

        static /* synthetic */ MarkdownText providesMarkdownParagraph$default(MarkdownEntryProvider markdownEntryProvider, String str, int i, Integer num, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesMarkdownParagraph");
            }
            if ((i2 & 4) != 0) {
                num = null;
            }
            return markdownEntryProvider.providesMarkdownParagraph(str, i, num);
        }

        default MarkdownText providesMarkdownParagraph(String line, int textStyle, Integer textColorRes) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new MarkdownParagraph(line, textStyle, textColorRes);
        }

        default MarkdownEntry providesMarkdownSeparator() {
            return new MarkdownSeparator();
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016Jj\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$ListItemSpan;", "Landroid/text/style/BulletSpan;", "context", "Landroid/content/Context;", "drawable", "Landroid/graphics/drawable/Drawable;", "<init>", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)V", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "margin", "", "getLeadingMargin", "first", "", "drawLeadingMargin", "", "canvas", "Landroid/graphics/Canvas;", "paint", "Landroid/graphics/Paint;", "x", "dir", RRWebVideoEvent.JsonKeys.TOP, "baseline", "bottom", "text", "", "start", "end", "layout", "Landroid/text/Layout;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ListItemSpan extends BulletSpan {
        private final Drawable drawable;
        private final int margin;

        public ListItemSpan(Context context, Drawable drawable) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            this.drawable = drawable;
            this.margin = context.getResources().getDimensionPixelSize(R.dimen.MarkdownBulletMargin);
        }

        public final Drawable getDrawable() {
            return this.drawable;
        }

        @Override // android.text.style.BulletSpan, android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean first) {
            return this.drawable.getIntrinsicWidth() + this.margin;
        }

        @Override // android.text.style.BulletSpan, android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int x, int dir, int r5, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout layout) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(paint, "paint");
            Intrinsics.checkNotNullParameter(text, "text");
            if (((Spanned) text).getSpanStart(this) == start) {
                Drawable drawable = this.drawable;
                drawable.setBounds(x, baseline - drawable.getIntrinsicHeight(), this.drawable.getIntrinsicWidth() + x, baseline);
                this.drawable.draw(canvas);
            }
        }
    }

    /* compiled from: MarkdownView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ds/components/MarkdownView$HeadingHighlightStyleSpan;", "Landroid/text/style/StyleSpan;", "context", "Landroid/content/Context;", "parentTextStyle", "", "boldColor", "<init>", "(Landroid/content/Context;II)V", "updateDrawState", "", "ds", "Landroid/text/TextPaint;", "updateMeasureState", "paint", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class HeadingHighlightStyleSpan extends StyleSpan {
        public static final int $stable = 8;
        private final int boldColor;
        private final Context context;
        private final int parentTextStyle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeadingHighlightStyleSpan(Context context, int i, int i2) {
            super(i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.parentTextStyle = i;
            this.boldColor = i2;
        }

        @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            super.updateDrawState(ds);
            ds.setTypeface(Typeface.create(ds.getTypeface(), this.parentTextStyle));
            ds.setColor(DSExtensionsKt.tokenToColor(this.context, this.boldColor));
            ds.setTextSkewX(0.0f);
            ds.setFakeBoldText(false);
        }

        @Override // android.text.style.StyleSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint paint) {
            Intrinsics.checkNotNullParameter(paint, "paint");
            super.updateMeasureState(paint);
            paint.setTextSkewX(0.0f);
        }
    }
}
