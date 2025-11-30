package com.moneyfarm.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionDetailedView.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u0010 \u001a\u00020\u000bH\u0016J+\u0010!\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010%\u001a\u00020\u001b¢\u0006\u0002\u0010&J\u0006\u0010\u000e\u001a\u00020#J\u0006\u0010'\u001a\u00020\rJ-\u0010(\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010*J\u0006\u0010\u0011\u001a\u00020#J\u0006\u0010+\u001a\u00020\rJ+\u0010,\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010%\u001a\u00020\u001b¢\u0006\u0002\u0010&J\u0006\u0010\u0013\u001a\u00020#J\u0006\u0010-\u001a\u00020\rJ&\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00103\u001a\u000200R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u00064"}, d2 = {"Lcom/moneyfarm/ui/SelectionDetailedView;", "Lcom/moneyfarm/ui/SelectionBaseView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedViewContent;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "text", "getText", "footer", "getFooter", "dividerHeaderText", "Landroid/view/View;", "getDividerHeaderText", "()Landroid/view/View;", "dividerTextFooter", "getDividerTextFooter", "elevate", "", "onViewInflated", "", "setContent", "view", "getContent", "setHeader", "txt", "", "textGravity", "sensitive", "(Ljava/lang/CharSequence;Ljava/lang/Integer;Z)V", "getHeaderView", "setText", "textStyle", "(Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTextView", "setFooter", "getFooterView", "setupCopyMode", "defaultText", "", "onCopiedText", "clipDataLabel", "clipDataText", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class SelectionDetailedView extends SelectionBaseView {
    public static final int $stable = 8;
    private SelectionDetailedViewContent mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SelectionDetailedView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getHeader() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getHeader();
    }

    public final TextView getText() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getText();
    }

    public final TextView getFooter() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getFooter();
    }

    public final View getDividerHeaderText() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getDividerHeaderText();
    }

    public final View getDividerTextFooter() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getDividerTextFooter();
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public SelectionDetailedView elevate(boolean elevate) {
        SelectionBaseView elevate2 = super.elevate(elevate);
        Intrinsics.checkNotNull(elevate2, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionDetailedView");
        return (SelectionDetailedView) elevate2;
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public void onViewInflated() {
        super.onViewInflated();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelectionDetailedViewContent selectionDetailedViewContent = new SelectionDetailedViewContent(context, null, 0, 6, null);
        this.mContent = selectionDetailedViewContent;
        selectionDetailedViewContent.setId(R.id.selection_detailed_view_content);
        SelectionDetailedViewContent selectionDetailedViewContent2 = this.mContent;
        if (selectionDetailedViewContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent2 = null;
        }
        super.setContent(selectionDetailedViewContent2);
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public SelectionDetailedViewContent getContent() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent != null) {
            return selectionDetailedViewContent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public static /* synthetic */ void setHeader$default(SelectionDetailedView selectionDetailedView, CharSequence charSequence, Integer num, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeader");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        selectionDetailedView.setHeader(charSequence, num, z);
    }

    public final void setHeader(CharSequence txt, Integer textGravity, boolean sensitive) {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        selectionDetailedViewContent.setHeader(txt, sensitive);
        if (textGravity != null) {
            getHeaderView().setGravity(textGravity.intValue());
        }
    }

    /* renamed from: getHeader */
    public final CharSequence m21243getHeader() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.m21246getHeader();
    }

    public final TextView getHeaderView() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getHeaderView();
    }

    public static /* synthetic */ void setText$default(SelectionDetailedView selectionDetailedView, CharSequence charSequence, Integer num, Integer num2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setText");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        selectionDetailedView.setText(charSequence, num, num2);
    }

    public final void setText(CharSequence txt, Integer textGravity, Integer textStyle) {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        SelectionDetailedViewContent selectionDetailedViewContent2 = null;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        selectionDetailedViewContent.setText(txt);
        if (textGravity != null) {
            getTextView().setGravity(textGravity.intValue());
        }
        if (textStyle != null) {
            int intValue = textStyle.intValue();
            SelectionDetailedViewContent selectionDetailedViewContent3 = this.mContent;
            if (selectionDetailedViewContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContent");
            } else {
                selectionDetailedViewContent2 = selectionDetailedViewContent3;
            }
            DSExtensionsKt.setTextStyle(selectionDetailedViewContent2.getTextView(), Integer.valueOf(intValue));
        }
    }

    /* renamed from: getText */
    public final CharSequence m21244getText() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.m21247getText();
    }

    public final TextView getTextView() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getTextView();
    }

    public static /* synthetic */ void setFooter$default(SelectionDetailedView selectionDetailedView, CharSequence charSequence, Integer num, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFooter");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        selectionDetailedView.setFooter(charSequence, num, z);
    }

    public final void setFooter(CharSequence txt, Integer textGravity, boolean sensitive) {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        selectionDetailedViewContent.setFooter(txt, sensitive);
        if (textGravity != null) {
            getFooterView().setGravity(textGravity.intValue());
        }
    }

    /* renamed from: getFooter */
    public final CharSequence m21242getFooter() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.m21245getFooter();
    }

    public final TextView getFooterView() {
        SelectionDetailedViewContent selectionDetailedViewContent = this.mContent;
        if (selectionDetailedViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContent = null;
        }
        return selectionDetailedViewContent.getFooterView();
    }

    public final void setupCopyMode(final String defaultText, final String onCopiedText, final String clipDataLabel, final String clipDataText) {
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        Intrinsics.checkNotNullParameter(onCopiedText, "onCopiedText");
        Intrinsics.checkNotNullParameter(clipDataLabel, "clipDataLabel");
        Intrinsics.checkNotNullParameter(clipDataText, "clipDataText");
        setText$default(this, defaultText, null, null, 6, null);
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("copy-01");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setStateIcon(IconInterface.drawable$default(icon, context, 20, 0, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, 4, null));
        setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.SelectionDetailedView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectionDetailedView.setupCopyMode$lambda$4(SelectionDetailedView.this, clipDataLabel, clipDataText, onCopiedText, defaultText, view);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [com.moneyfarm.ui.SelectionDetailedView$setupCopyMode$1$timer$1] */
    public static final void setupCopyMode$lambda$4(SelectionDetailedView selectionDetailedView, String str, String str2, String str3, final String str4, View view) {
        selectionDetailedView.setEnabled(false);
        Object systemService = view.getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, str2));
        ?? r7 = new CountDownTimer() { // from class: com.moneyfarm.ui.SelectionDetailedView$setupCopyMode$1$timer$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1500L, 1500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                SelectionDetailedView.setText$default(SelectionDetailedView.this, str4, null, null, 6, null);
                SelectionDetailedView.this.setEnabled(true);
            }
        };
        setText$default(selectionDetailedView, str3, null, null, 6, null);
        r7.start();
    }
}
