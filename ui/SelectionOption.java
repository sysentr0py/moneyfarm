package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentSelectionOptionBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ui.TagView;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionOption.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJY\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u000fH\u0002J\u0006\u0010\u001d\u001a\u00020\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/moneyfarm/ui/SelectionOption;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentSelectionOptionBinding;", "checkboxState", "Lcom/moneyfarm/ui/SelectionOption$CheckboxState;", "setupComponent", "", "title", "", "state", "subtitle", "badge", "Lcom/moneyfarm/ui/SelectionOption$Badge;", "illustration", "onTap", "Landroid/view/View$OnClickListener;", UrlHandler.ACTION, "Lcom/moneyfarm/ui/SelectionOption$Action;", "(Ljava/lang/String;Lcom/moneyfarm/ui/SelectionOption$CheckboxState;Ljava/lang/String;Lcom/moneyfarm/ui/SelectionOption$Badge;Ljava/lang/Integer;Landroid/view/View$OnClickListener;Lcom/moneyfarm/ui/SelectionOption$Action;)V", "handleCheckedState", "getCheckState", "Badge", "Action", "CheckboxState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SelectionOption extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentSelectionOptionBinding binding;
    private CheckboxState checkboxState;

    /* compiled from: SelectionOption.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckboxState.values().length];
            try {
                iArr[CheckboxState.INDETERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckboxState.CHECKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckboxState.UNCHECKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionOption(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionOption(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionOption(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentSelectionOptionBinding inflate = UiComponentSelectionOptionBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.checkboxState = CheckboxState.UNCHECKED;
    }

    public /* synthetic */ SelectionOption(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: SelectionOption.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/SelectionOption$Badge;", "", "text", "", "style", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ui/TagView$Style;)V", "getText", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ui/TagView$Style;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Badge {
        public static final int $stable = 0;
        private final TagView.Style style;
        private final String text;

        public static /* synthetic */ Badge copy$default(Badge badge, String str, TagView.Style style, int i, Object obj) {
            if ((i & 1) != 0) {
                str = badge.text;
            }
            if ((i & 2) != 0) {
                style = badge.style;
            }
            return badge.copy(str, style);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final TagView.Style getStyle() {
            return this.style;
        }

        public final Badge copy(String text, TagView.Style style) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(style, "style");
            return new Badge(text, style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.areEqual(this.text, badge.text) && Intrinsics.areEqual(this.style, badge.style);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.style.hashCode();
        }

        public String toString() {
            return "Badge(text=" + this.text + ", style=" + this.style + ")";
        }

        public Badge(String text, TagView.Style style) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(style, "style");
            this.text = text;
            this.style = style;
        }

        public final TagView.Style getStyle() {
            return this.style;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* compiled from: SelectionOption.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/SelectionOption$Action;", "", "text", "", "onTap", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getText", "()Ljava/lang/String;", "getOnTap", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Action {
        public static final int $stable = 8;
        private final View.OnClickListener onTap;
        private final String text;

        public static /* synthetic */ Action copy$default(Action action, String str, View.OnClickListener onClickListener, int i, Object obj) {
            if ((i & 1) != 0) {
                str = action.text;
            }
            if ((i & 2) != 0) {
                onClickListener = action.onTap;
            }
            return action.copy(str, onClickListener);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final View.OnClickListener getOnTap() {
            return this.onTap;
        }

        public final Action copy(String text, View.OnClickListener onTap) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(onTap, "onTap");
            return new Action(text, onTap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.areEqual(this.text, action.text) && Intrinsics.areEqual(this.onTap, action.onTap);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.onTap.hashCode();
        }

        public String toString() {
            return "Action(text=" + this.text + ", onTap=" + this.onTap + ")";
        }

        public Action(String text, View.OnClickListener onTap) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(onTap, "onTap");
            this.text = text;
            this.onTap = onTap;
        }

        public final View.OnClickListener getOnTap() {
            return this.onTap;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SelectionOption.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ui/SelectionOption$CheckboxState;", "", "<init>", "(Ljava/lang/String;I)V", "UNCHECKED", "CHECKED", "INDETERMINATE", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class CheckboxState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CheckboxState[] $VALUES;
        public static final CheckboxState UNCHECKED = new CheckboxState("UNCHECKED", 0);
        public static final CheckboxState CHECKED = new CheckboxState("CHECKED", 1);
        public static final CheckboxState INDETERMINATE = new CheckboxState("INDETERMINATE", 2);

        private static final /* synthetic */ CheckboxState[] $values() {
            return new CheckboxState[]{UNCHECKED, CHECKED, INDETERMINATE};
        }

        public static EnumEntries<CheckboxState> getEntries() {
            return $ENTRIES;
        }

        public static CheckboxState valueOf(String str) {
            return (CheckboxState) Enum.valueOf(CheckboxState.class, str);
        }

        public static CheckboxState[] values() {
            return (CheckboxState[]) $VALUES.clone();
        }

        private CheckboxState(String str, int i) {
        }

        static {
            CheckboxState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0050, code lost:
    
        if (r5 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setupComponent(String title, CheckboxState state, String subtitle, Badge badge, Integer illustration, final View.OnClickListener onTap, Action action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        this.checkboxState = state;
        UiComponentSelectionOptionBinding uiComponentSelectionOptionBinding = this.binding;
        uiComponentSelectionOptionBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.SelectionOption$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectionOption.setupComponent$lambda$8$lambda$0(SelectionOption.this, onTap, view);
            }
        });
        uiComponentSelectionOptionBinding.title.setText(title);
        TextView subtitle2 = uiComponentSelectionOptionBinding.subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle2, "subtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(subtitle2, subtitle);
        handleCheckedState();
        if (badge != null) {
            TagView tagView = uiComponentSelectionOptionBinding.badge;
            tagView.setText(badge.getText());
            tagView.setStyle(badge.getStyle());
            Intrinsics.checkNotNull(tagView);
            tagView.setVisibility(0);
        }
        TagView badge2 = uiComponentSelectionOptionBinding.badge;
        Intrinsics.checkNotNullExpressionValue(badge2, "badge");
        badge2.setVisibility(8);
        Unit unit = Unit.INSTANCE;
        if (illustration != null) {
            illustration.intValue();
            ImageView illustration2 = uiComponentSelectionOptionBinding.illustration;
            Intrinsics.checkNotNullExpressionValue(illustration2, "illustration");
            isNotAttached.setImageResourceAndHideIfEmpty(illustration2, illustration.intValue());
        } else {
            ImageView illustration3 = uiComponentSelectionOptionBinding.illustration;
            Intrinsics.checkNotNullExpressionValue(illustration3, "illustration");
            illustration3.setVisibility(8);
        }
        if (action != null) {
            LinkSimple linkSimple = uiComponentSelectionOptionBinding.action;
            linkSimple.setStyle(LinkStyle.Normal);
            linkSimple.setText(action.getText());
            linkSimple.setOnClickListener(action.getOnTap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$8$lambda$0(SelectionOption selectionOption, View.OnClickListener onClickListener, View view) {
        selectionOption.checkboxState = selectionOption.checkboxState == CheckboxState.CHECKED ? CheckboxState.UNCHECKED : CheckboxState.CHECKED;
        selectionOption.handleCheckedState();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private final void handleCheckedState() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.checkboxState.ordinal()];
        if (i == 1) {
            ImageView state = this.binding.state;
            Intrinsics.checkNotNullExpressionValue(state, "state");
            isNotAttached.setImageResourceAndHideIfEmpty(state, R.drawable.ic_checkbox_partial);
            this.binding.constraintLayout.setSelected(true);
            return;
        }
        if (i == 2) {
            ImageView state2 = this.binding.state;
            Intrinsics.checkNotNullExpressionValue(state2, "state");
            isNotAttached.setImageResourceAndHideIfEmpty(state2, R.drawable.ic_checkbox_filled);
            this.binding.constraintLayout.setSelected(true);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ImageView state3 = this.binding.state;
        Intrinsics.checkNotNullExpressionValue(state3, "state");
        isNotAttached.setImageResourceAndHideIfEmpty(state3, R.drawable.ic_checkbox_empty);
        this.binding.constraintLayout.setSelected(false);
    }

    /* renamed from: getCheckState, reason: from getter */
    public final CheckboxState getCheckboxState() {
        return this.checkboxState;
    }
}
