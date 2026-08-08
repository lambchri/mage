package mage.cards.f;

import mage.abilities.common.delayed.WhenTargetDiesDelayedTriggeredAbility;
import mage.abilities.condition.common.ControlYourCommanderCondition;
import mage.abilities.effects.Effect;
import mage.abilities.effects.common.BecomesMonarchSourceEffect;
import mage.abilities.effects.common.CreateDelayedTriggeredAbilityEffect;
import mage.abilities.effects.common.FightTargetsEffect;
import mage.abilities.effects.common.counter.AddCountersTargetEffect;
import mage.cards.CardImpl;
import mage.cards.CardSetInfo;
import mage.constants.CardType;
import mage.counters.CounterType;
import mage.target.TargetPermanent;
import mage.target.common.TargetControlledCreaturePermanent;
import mage.target.common.TargetOpponentsCreaturePermanent;

import java.util.UUID;

import static mage.filter.StaticFilters.FILTER_CREATURE_YOU_DONT_CONTROL;

public final class FightForTheThrone extends CardImpl {

    public FightForTheThrone(UUID ownerId, CardSetInfo setInfo) {
        super(ownerId, setInfo, new CardType[]{CardType.INSTANT}, "{1}{G}");

        //Put a +1/+1 counter on target creature you control.
        this.getSpellAbility().addEffect(new AddCountersTargetEffect(CounterType.P1P1.createInstance()));

        //Then it fights target creature an opponent controls.
        this.getSpellAbility().addEffect(new FightTargetsEffect().setText(
                "Then that creature fights target creature you don't control. " +
                        "<i>(Each deals damage equal to its power to the other.)</i>"
        ));
        this.getSpellAbility().addTarget(new TargetControlledCreaturePermanent());
        this.getSpellAbility().addTarget(new TargetPermanent(FILTER_CREATURE_YOU_DONT_CONTROL));

        Effect MonarchEffect = new BecomesMonarchSourceEffect();
        WhenTargetDiesDelayedTriggeredAbility WhenTargetDiesDelayedTriggeredAbility = new WhenTargetDiesDelayedTriggeredAbility(MonarchEffect);
        WhenTargetDiesDelayedTriggeredAbility.withInterveningIf(ControlYourCommanderCondition.instance);

        //When the creature an opponent controls dies this turn, if you control your commander, you become the monarch.
        this.getSpellAbility().addEffect(new CreateDelayedTriggeredAbilityEffect(WhenTargetDiesDelayedTriggeredAbility));
    }

    private FightForTheThrone(final FightForTheThrone card) {
        super(card);
    }

    @Override
    public FightForTheThrone copy() {
        return new FightForTheThrone(this);
    }
}