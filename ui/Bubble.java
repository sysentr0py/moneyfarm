package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentBubbleBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Bubble.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/Bubble;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentBubbleBinding;", "setTitle", "", "txt", "", "setMarkdown", "setAvatar", "avatar", "Lcom/moneyfarm/ui/Bubble$Avatar;", "Avatar", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class Bubble extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentBubbleBinding binding;

    /* compiled from: Bubble.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Avatar.values().length];
            try {
                iArr[Avatar.MfLogo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Avatar.FemaleCRM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Avatar.MaleCRM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Avatar.FemaleAvatar.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Avatar.MaleAvatar1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Avatar.MaleAvatar2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bubble(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bubble(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bubble(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentBubbleBinding inflate = UiComponentBubbleBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setAvatar(Avatar.MfLogo);
        setTitle(null);
        setMarkdown(null);
    }

    public /* synthetic */ Bubble(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Bubble.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/Bubble$Avatar;", "", "<init>", "(Ljava/lang/String;I)V", "MfLogo", "FemaleCRM", "MaleCRM", "FemaleAvatar", "MaleAvatar1", "MaleAvatar2", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Avatar {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Avatar[] $VALUES;
        public static final Avatar MfLogo = new Avatar("MfLogo", 0);
        public static final Avatar FemaleCRM = new Avatar("FemaleCRM", 1);
        public static final Avatar MaleCRM = new Avatar("MaleCRM", 2);
        public static final Avatar FemaleAvatar = new Avatar("FemaleAvatar", 3);
        public static final Avatar MaleAvatar1 = new Avatar("MaleAvatar1", 4);
        public static final Avatar MaleAvatar2 = new Avatar("MaleAvatar2", 5);

        private static final /* synthetic */ Avatar[] $values() {
            return new Avatar[]{MfLogo, FemaleCRM, MaleCRM, FemaleAvatar, MaleAvatar1, MaleAvatar2};
        }

        public static EnumEntries<Avatar> getEntries() {
            return $ENTRIES;
        }

        public static Avatar valueOf(String str) {
            return (Avatar) Enum.valueOf(Avatar.class, str);
        }

        public static Avatar[] values() {
            return (Avatar[]) $VALUES.clone();
        }

        private Avatar(String str, int i) {
        }

        static {
            Avatar[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final void setTitle(CharSequence txt) {
        TextView bubbleTitle = this.binding.bubbleTitle;
        Intrinsics.checkNotNullExpressionValue(bubbleTitle, "bubbleTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(bubbleTitle, txt);
    }

    public final void setMarkdown(CharSequence txt) {
        MarkdownView bubbleMarkdown = this.binding.bubbleMarkdown;
        Intrinsics.checkNotNullExpressionValue(bubbleMarkdown, "bubbleMarkdown");
        DSExtensionsKt.setTextAndHideIfEmpty(bubbleMarkdown, txt);
    }

    public final void setAvatar(Avatar avatar) {
        int i;
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        ImageView imageView = this.binding.bubbleAvatar;
        switch (WhenMappings.$EnumSwitchMapping$0[avatar.ordinal()]) {
            case 1:
                i = R.drawable.ic_avatar_mf_logo;
                break;
            case 2:
                i = R.drawable.ic_avatar_crm_female;
                break;
            case 3:
                i = R.drawable.ic_avatar_crm_male;
                break;
            case 4:
                i = R.drawable.ic_avatar_generic_female;
                break;
            case 5:
                i = R.drawable.ic_avatar_generic_male_1;
                break;
            case 6:
                i = R.drawable.ic_avatar_generic_male_2;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        imageView.setImageResource(i);
    }
}
