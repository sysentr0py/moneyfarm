package com.moneyfarm.sections.thematics.flow.mappers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.mapper.Mapper;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.thematics.models.UITheme;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UIThemeMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/mappers/UIThemeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/sections/thematics/models/Theme;", "Lcom/moneyfarm/sections/thematics/models/UITheme;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class UIThemeMapper implements Mapper<Theme, UITheme> {
    public static final int $stable = 0;

    @Override // com.moneyfarm.domain.mapper.Mapper
    public UITheme mapFrom(Theme from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new UITheme(from.getId(), MfS.INSTANCE.smithers("thematics.theme." + from.getId() + ".name", new MfSParam[0]), isNotAttached.getIllustration(from.getType()), from.isESG());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Theme mapTo(UITheme to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("Mapper direction is not supported.");
    }
}
