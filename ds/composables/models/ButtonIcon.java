package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonIcon.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ButtonIcon;", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "Left", "Right", "Lcom/moneyfarm/ds/composables/models/ButtonIcon$Left;", "Lcom/moneyfarm/ds/composables/models/ButtonIcon$Right;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class ButtonIcon {
    public static final int $stable = 8;
    private final IconInterface icon;

    public /* synthetic */ ButtonIcon(IconInterface iconInterface, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconInterface);
    }

    /* compiled from: ButtonIcon.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ButtonIcon$Left;", "Lcom/moneyfarm/ds/composables/models/ButtonIcon;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;)V", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Left extends ButtonIcon {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Left(IconInterface icon) {
            super(icon, null);
            Intrinsics.checkNotNullParameter(icon, "icon");
        }
    }

    private ButtonIcon(IconInterface iconInterface) {
        this.icon = iconInterface;
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    /* compiled from: ButtonIcon.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/composables/models/ButtonIcon$Right;", "Lcom/moneyfarm/ds/composables/models/ButtonIcon;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;)V", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Right extends ButtonIcon {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Right(IconInterface icon) {
            super(icon, null);
            Intrinsics.checkNotNullParameter(icon, "icon");
        }
    }
}
