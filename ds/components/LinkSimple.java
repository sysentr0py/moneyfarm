package com.moneyfarm.ds.components;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.utils.TypefaceUtils;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: LinkSimple.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\rJ0\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\n2\b\b\u0003\u0010\u0016\u001a\u00020\nR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/components/LinkSimple;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mStyle", "Lcom/moneyfarm/ds/components/models/LinkStyle;", "setStyle", "style", "setIcon", "", "iconLeft", "Lcom/moneyfarm/ds/IconInterface;", "iconRight", "iconSizeDp", "iconMarginRes", "Companion", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LinkSimple extends AppCompatTextView {
    private LinkStyle mStyle;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LinkSimple.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LinkStyle.values().length];
            try {
                iArr[LinkStyle.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkStyle.NormalNegative.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkStyle.OnFeedbackLight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LinkStyle.OnFeedbackLightest.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LinkStyle.OnFeedbackRegular.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LinkStyle.OnFeedbackStrong.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LinkStyle.Small.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LinkStyle.SmallNegative.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[LinkStyle.SmallOnFeedbackLightest.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkSimple(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        getPaint().setUnderlineText(true);
        setStyle(LinkStyle.Normal);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkSimple(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getPaint().setUnderlineText(true);
        setStyle(LinkStyle.Normal);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkSimple(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getPaint().setUnderlineText(true);
        setStyle(LinkStyle.Normal);
    }

    public final LinkSimple setStyle(LinkStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.mStyle = style;
        LinkStyle linkStyle = null;
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                setTextAppearance(R.style.Label2);
                LinkSimple linkSimple = this;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Companion companion = INSTANCE;
                LinkStyle linkStyle2 = this.mStyle;
                if (linkStyle2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStyle");
                } else {
                    linkStyle = linkStyle2;
                }
                DSExtensionsKt.setTextColorSelector(linkSimple, DSExtensionsKt.tokenToColor(context, companion.colorRes(linkStyle)));
                return this;
            case 7:
            case 8:
            case 9:
                setTextAppearance(R.style.Label3);
                LinkSimple linkSimple2 = this;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Companion companion2 = INSTANCE;
                LinkStyle linkStyle3 = this.mStyle;
                if (linkStyle3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStyle");
                } else {
                    linkStyle = linkStyle3;
                }
                DSExtensionsKt.setTextColorSelector(linkSimple2, DSExtensionsKt.tokenToColor(context2, companion2.colorRes(linkStyle)));
                return this;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ void setIcon$default(LinkSimple linkSimple, IconInterface iconInterface, IconInterface iconInterface2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            iconInterface = null;
        }
        if ((i3 & 2) != 0) {
            iconInterface2 = null;
        }
        if ((i3 & 8) != 0) {
            i2 = R.dimen.CommonMargin8;
        }
        linkSimple.setIcon(iconInterface, iconInterface2, i, i2);
    }

    public final void setIcon(IconInterface iconLeft, IconInterface iconRight, int iconSizeDp, int iconMarginRes) {
        int i;
        Drawable drawable;
        Drawable drawable2;
        setCompoundDrawablePadding(getResources().getDimensionPixelSize(iconMarginRes));
        if (iconLeft != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Companion companion = INSTANCE;
            LinkStyle linkStyle = this.mStyle;
            if (linkStyle == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStyle");
                linkStyle = null;
            }
            int colorRes = companion.colorRes(linkStyle);
            i = iconSizeDp;
            drawable = IconInterface.drawable$default(iconLeft, context, i, 0, colorRes, 4, null);
        } else {
            i = iconSizeDp;
            drawable = null;
        }
        if (iconRight != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Companion companion2 = INSTANCE;
            LinkStyle linkStyle2 = this.mStyle;
            if (linkStyle2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStyle");
                linkStyle2 = null;
            }
            drawable2 = IconInterface.drawable$default(iconRight, context2, i, 0, companion2.colorRes(linkStyle2), 4, null);
        } else {
            drawable2 = null;
        }
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, drawable2, (Drawable) null);
    }

    /* compiled from: LinkSimple.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0005J4\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u0013J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0002¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ds/components/LinkSimple$Companion;", "", "<init>", "()V", "colorRes", "", "style", "Lcom/moneyfarm/ds/components/models/LinkStyle;", "getTypefaceSpan", "Lcom/moneyfarm/ds/utils/TypefaceUtils$Companion$CustomTypefaceSpan;", "context", "Landroid/content/Context;", "setupLinks", "", "textView", "Landroid/widget/TextView;", "html", "", "onLinkClick", "Lkotlin/Function1;", "fromHtmlCompat", "Landroid/text/Spanned;", "text", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: LinkSimple.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LinkStyle.values().length];
                try {
                    iArr[LinkStyle.Normal.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LinkStyle.Small.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LinkStyle.NormalNegative.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LinkStyle.SmallNegative.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[LinkStyle.OnFeedbackLight.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[LinkStyle.OnFeedbackLightest.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[LinkStyle.SmallOnFeedbackLightest.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[LinkStyle.OnFeedbackRegular.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[LinkStyle.OnFeedbackStrong.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int colorRes(LinkStyle style) {
            switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
                case 1:
                case 2:
                    return R.color.AccentBaseSecondaryRegular;
                case 3:
                case 4:
                    return R.color.InterfaceFeedbackNegativeStrong;
                case 5:
                    return R.color.InterfaceOnFeedbackLight;
                case 6:
                case 7:
                    return R.color.InterfaceOnFeedbackLightest;
                case 8:
                    return R.color.InterfaceOnFeedbackRegular;
                case 9:
                    return R.color.InterfaceOnFeedbackStrong;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final TypefaceUtils.Companion.CustomTypefaceSpan getTypefaceSpan(final Context context, final int colorRes) {
            Intrinsics.checkNotNullParameter(context, "context");
            Typeface typeface = TypefaceUtils.INSTANCE.getTypeface(context, R.font.font_family_inter_semibold);
            return typeface != null ? new TypefaceUtils.Companion.CustomTypefaceSpan(typeface) { // from class: com.moneyfarm.ds.components.LinkSimple$Companion$getTypefaceSpan$1$1
                @Override // com.moneyfarm.ds.utils.TypefaceUtils.Companion.CustomTypefaceSpan, android.text.style.TypefaceSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(true);
                    ds.setColor(DSExtensionsKt.tokenToColor(context, colorRes));
                }
            } : null;
        }

        private static final void setupLinks$makeLink(TextView textView, LinkStyle linkStyle, SpannableStringBuilder spannableStringBuilder, final URLSpan uRLSpan, final Function1<? super String, Unit> function1) {
            int i;
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            int spanFlags = spannableStringBuilder.getSpanFlags(uRLSpan);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.moneyfarm.ds.components.LinkSimple$Companion$setupLinks$makeLink$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Function1<String, Unit> function12 = function1;
                    String url = uRLSpan.getURL();
                    Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                    function12.invoke(url);
                }
            }, spanStart, spanEnd, spanFlags);
            Companion companion = LinkSimple.INSTANCE;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TypefaceUtils.Companion.CustomTypefaceSpan typefaceSpan = companion.getTypefaceSpan(context, LinkSimple.INSTANCE.colorRes(linkStyle));
            if (typefaceSpan != null) {
                spannableStringBuilder.setSpan(typefaceSpan, spanStart, spanEnd, spanFlags);
            }
            Resources resources = textView.getResources();
            switch (WhenMappings.$EnumSwitchMapping$0[linkStyle.ordinal()]) {
                case 1:
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                    i = R.dimen.Typography_Label2;
                    break;
                case 2:
                case 4:
                case 7:
                    i = R.dimen.Typography_Label3;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(resources.getDimensionPixelSize(i)), spanStart, spanEnd, spanFlags);
            spannableStringBuilder.removeSpan(uRLSpan);
        }

        public final void setupLinks(TextView textView, LinkStyle style, String html, final Function1<? super String, Unit> onLinkClick) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setLinkTextColor(DSExtensionsKt.tokenToColor(context, colorRes(style)));
            Spanned fromHtmlCompat = fromHtmlCompat(html);
            if (fromHtmlCompat == null) {
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fromHtmlCompat);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, fromHtmlCompat.length(), URLSpan.class);
            Intrinsics.checkNotNull(uRLSpanArr);
            for (URLSpan uRLSpan : uRLSpanArr) {
                Intrinsics.checkNotNull(uRLSpan);
                setupLinks$makeLink(textView, style, spannableStringBuilder, uRLSpan, new Function1() { // from class: com.moneyfarm.ds.components.LinkSimple$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit unit;
                        unit = LinkSimple.Companion.setupLinks$lambda$3$lambda$2(Function1.this, (String) obj);
                        return unit;
                    }
                });
            }
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }

        public static final Unit setupLinks$lambda$3$lambda$2(Function1 function1, String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            function1.invoke(link);
            return Unit.INSTANCE;
        }

        private final Spanned fromHtmlCompat(String text) {
            String replace$default;
            if (text == null || (replace$default = StringsKt.replace$default(text, "\\n", "<br>", false, 4, (Object) null)) == null) {
                return null;
            }
            return Html.fromHtml(replace$default, 0);
        }
    }
}
